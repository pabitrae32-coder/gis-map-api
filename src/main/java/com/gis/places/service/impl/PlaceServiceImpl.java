package com.gis.places.service.impl;

import com.gis.places.config.AppProperties;
import com.gis.places.dto.CreatePlaceRequest;
import com.gis.places.dto.DistanceResponse;
import com.gis.places.entity.Place;
import com.gis.places.exception.ResourceNotFoundException;
import com.gis.places.repository.PlaceRepository;
import com.gis.places.service.PlaceService;
import com.gis.places.util.CoordinateValidator;
import com.gis.places.util.GeoJsonMapper;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.PrecisionModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * Default implementation of PlaceService using PostGIS for spatial queries
 * (ST_DWithin for nearby, ST_Distance/ORDER BY for nearest and distance).
 */
@Service
public class PlaceServiceImpl implements PlaceService {

    private static final int SRID_WGS84 = 4326;
    private static final String SYSTEM_USER = "system";

    private final PlaceRepository placeRepository;
    private final GeoJsonMapper geoJsonMapper;
    private final CoordinateValidator coordinateValidator;
    private final AppProperties appProperties;
    private final GeometryFactory geometryFactory;

    public PlaceServiceImpl(PlaceRepository placeRepository,
                            GeoJsonMapper geoJsonMapper,
                            CoordinateValidator coordinateValidator,
                            AppProperties appProperties) {
        this.placeRepository = placeRepository;
        this.geoJsonMapper = geoJsonMapper;
        this.coordinateValidator = coordinateValidator;
        this.appProperties = appProperties;
        this.geometryFactory = new GeometryFactory(new PrecisionModel(), SRID_WGS84);
    }

    @Override
    @Transactional
    public Map<String, Object> create(CreatePlaceRequest request) {
        coordinateValidator.validateLatLon(request.getLat(), request.getLon());
        Place place = new Place();
        place.setName(request.getName().trim());
        place.setType(request.getType().trim());
        place.setCreatedBy(SYSTEM_USER);
        place.setActive(true);
        org.locationtech.jts.geom.Point point = geometryFactory.createPoint(
                new Coordinate(request.getLon(), request.getLat())
        );
        place.setLocation(point);
        Place saved = placeRepository.save(place);
        return geoJsonMapper.toFeature(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> findAll() {
        List<Place> places = placeRepository.findAllByActiveTrue();
        return geoJsonMapper.toFeatureCollection(places);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> findNearby(double lat, double lon, double radiusKm) {
        coordinateValidator.validateLatLon(lat, lon);
        coordinateValidator.validateRadiusKm(radiusKm);
        double radiusMeters = radiusKm * 1000.0;
        List<Place> places = placeRepository.findNearbyActive(lat, lon, radiusMeters);
        return geoJsonMapper.toFeatureCollection(places);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> findNearest(double lat, double lon) {
        coordinateValidator.validateLatLon(lat, lon);
        return placeRepository.findNearestActive(lat, lon)
                .map(geoJsonMapper::toFeature)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No place found for the given coordinates",
                        com.gis.places.constants.ErrorCodes.NO_PLACE_NEARBY
                ));
    }

    @Override
    @Transactional(readOnly = true)
    public DistanceResponse getDistance(double lat1, double lon1, double lat2, double lon2) {
        coordinateValidator.validateLatLon(lat1, lon1);
        coordinateValidator.validateLatLon(lat2, lon2);
        double meters = placeRepository.calculateDistanceMeters(lat1, lon1, lat2, lon2);
        double km = meters / 1000.0;
        return new DistanceResponse(km);
    }
}
