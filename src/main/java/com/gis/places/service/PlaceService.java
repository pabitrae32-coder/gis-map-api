package com.gis.places.service;

import com.gis.places.dto.CreatePlaceRequest;
import com.gis.places.dto.DistanceResponse;

import java.util.Map;

/**
 * Service contract for place management and spatial queries (nearby, nearest, distance).
 * Implementations use PostGIS for geography-based distance and filtering.
 */
public interface PlaceService {

    Map<String, Object> create(CreatePlaceRequest request);

    Map<String, Object> findAll();

    Map<String, Object> findNearby(double lat, double lon, double radiusKm);

    Map<String, Object> findNearest(double lat, double lon);

    DistanceResponse getDistance(double lat1, double lon1, double lat2, double lon2);
}
