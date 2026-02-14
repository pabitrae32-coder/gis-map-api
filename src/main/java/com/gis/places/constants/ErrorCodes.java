package com.gis.places.constants;

/**
 * Centralized error codes for API responses. Used by exception handler and clients.
 */
public final class ErrorCodes {

    private ErrorCodes() {
    }

    public static final String VALIDATION_FAILED = "VALIDATION_FAILED";
    public static final String INVALID_COORDINATES = "INVALID_COORDINATES";
    public static final String INVALID_RADIUS = "INVALID_RADIUS";
    public static final String PLACE_NOT_FOUND = "PLACE_NOT_FOUND";
    public static final String NO_PLACE_NEARBY = "NO_PLACE_NEARBY";
    public static final String INTERNAL_ERROR = "INTERNAL_ERROR";
}
