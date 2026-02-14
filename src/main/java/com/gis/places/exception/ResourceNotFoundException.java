package com.gis.places.exception;

import com.gis.places.constants.ErrorCodes;

public class ResourceNotFoundException extends RuntimeException {

    private final String errorCode;

    public ResourceNotFoundException(String message) {
        super(message);
        this.errorCode = ErrorCodes.PLACE_NOT_FOUND;
    }

    public ResourceNotFoundException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode != null ? errorCode : ErrorCodes.PLACE_NOT_FOUND;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
