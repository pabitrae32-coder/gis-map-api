package com.gis.places.exception;

import com.gis.places.constants.ErrorCodes;

public class InvalidRequestException extends RuntimeException {

    private final String errorCode;
    private final String field;

    public InvalidRequestException(String message) {
        super(message);
        this.errorCode = ErrorCodes.VALIDATION_FAILED;
        this.field = null;
    }

    public InvalidRequestException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode != null ? errorCode : ErrorCodes.VALIDATION_FAILED;
        this.field = null;
    }

    public InvalidRequestException(String message, String errorCode, String field) {
        super(message);
        this.errorCode = errorCode != null ? errorCode : ErrorCodes.VALIDATION_FAILED;
        this.field = field;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getField() {
        return field;
    }
}
