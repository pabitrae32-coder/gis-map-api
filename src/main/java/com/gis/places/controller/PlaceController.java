package com.gis.places.controller;

import com.gis.places.config.AppProperties;
import com.gis.places.constants.ApiConstants;
import com.gis.places.dto.CreatePlaceRequest;
import com.gis.places.dto.DistanceResponse;
import com.gis.places.service.PlaceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * REST controller for the Places API. Exposes CRUD and spatial operations
 * (create, list, nearby, nearest, distance) with GeoJSON responses.
 */
@RestController
@RequestMapping(value = ApiConstants.API_BASE + ApiConstants.PLACES, produces = MediaType.APPLICATION_JSON_VALUE)
public class PlaceController {

    private final PlaceService placeService;
    private final AppProperties appProperties;

    public PlaceController(PlaceService placeService, AppProperties appProperties) {
        this.placeService = placeService;
        this.appProperties = appProperties;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody CreatePlaceRequest request) {
        Map<String, Object> feature = placeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(feature);
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> findAll() {
        Map<String, Object> featureCollection = placeService.findAll();
        return ResponseEntity.ok(featureCollection);
    }

    @GetMapping(ApiConstants.PLACES_NEARBY)
    public ResponseEntity<Map<String, Object>> nearby(
            @RequestParam(ApiConstants.PARAM_LAT) double lat,
            @RequestParam(ApiConstants.PARAM_LON) double lon,
            @RequestParam(value = ApiConstants.PARAM_RADIUS_KM, required = false) Double radiusKm) {
        double radius = radiusKm != null ? radiusKm : appProperties.getPlace().getDefaultRadiusKm();
        Map<String, Object> featureCollection = placeService.findNearby(lat, lon, radius);
        return ResponseEntity.ok(featureCollection);
    }

    @GetMapping(ApiConstants.PLACES_NEAREST)
    public ResponseEntity<Map<String, Object>> nearest(
            @RequestParam(ApiConstants.PARAM_LAT) double lat,
            @RequestParam(ApiConstants.PARAM_LON) double lon) {
        Map<String, Object> feature = placeService.findNearest(lat, lon);
        return ResponseEntity.ok(feature);
    }

    @GetMapping(ApiConstants.PLACES_DISTANCE)
    public ResponseEntity<DistanceResponse> distance(
            @RequestParam(ApiConstants.PARAM_LAT1) double lat1,
            @RequestParam(ApiConstants.PARAM_LON1) double lon1,
            @RequestParam(ApiConstants.PARAM_LAT2) double lat2,
            @RequestParam(ApiConstants.PARAM_LON2) double lon2) {
        DistanceResponse response = placeService.getDistance(lat1, lon1, lat2, lon2);
        return ResponseEntity.ok(response);
    }
}
