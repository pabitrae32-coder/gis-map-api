package com.gis.places.util;

import com.gis.places.config.AppProperties;
import com.gis.places.constants.ErrorCodes;
import com.gis.places.exception.InvalidRequestException;
import org.springframework.stereotype.Component;

@Component
public class CoordinateValidator {

    private static final double MIN_LAT = -90.0;
    private static final double MAX_LAT = 90.0;
    private static final double MIN_LON = -180.0;
    private static final double MAX_LON = 180.0;

    private final AppProperties appProperties;

    public CoordinateValidator(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    public void validateLatLon(double lat, double lon) {
        if (lat < MIN_LAT || lat > MAX_LAT) {
            throw new InvalidRequestException(
                    "Latitude must be between -90 and 90",
                    ErrorCodes.INVALID_COORDINATES,
                    "lat"
            );
        }
        if (lon < MIN_LON || lon > MAX_LON) {
            throw new InvalidRequestException(
                    "Longitude must be between -180 and 180",
                    ErrorCodes.INVALID_COORDINATES,
                    "lon"
            );
        }
    }

    public void validateRadiusKm(double radiusKm) {
        double max = appProperties.getPlace().getMaxRadiusKm();
        if (radiusKm <= 0) {
            throw new InvalidRequestException(
                    "Radius must be greater than zero",
                    ErrorCodes.INVALID_RADIUS,
                    "radiusKm"
            );
        }
        if (radiusKm > max) {
            throw new InvalidRequestException(
                    "Radius must not exceed " + max + " km",
                    ErrorCodes.INVALID_RADIUS,
                    "radiusKm"
            );
        }
    }
}
