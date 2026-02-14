package com.gis.places.constants;

/**
 * Centralized API path and parameter constants. Avoid hardcoding in controllers and services.
 */
public final class ApiConstants {

    private ApiConstants() {
    }

    public static final String API_BASE = "/api";
    public static final String PLACES = "/places";
    public static final String PLACES_NEARBY = "/nearby";
    public static final String PLACES_NEAREST = "/nearest";
    public static final String PLACES_DISTANCE = "/distance";

    public static final String PARAM_LAT = "lat";
    public static final String PARAM_LON = "lon";
    public static final String PARAM_RADIUS_KM = "radiusKm";
    public static final String PARAM_LAT1 = "lat1";
    public static final String PARAM_LON1 = "lon1";
    public static final String PARAM_LAT2 = "lat2";
    public static final String PARAM_LON2 = "lon2";
}
