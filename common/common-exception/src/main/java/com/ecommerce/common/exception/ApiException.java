package com.ecommerce.common.exception;

import com.ecommerce.common.exception.model.ErrorCode;

public class ApiException extends RuntimeException {

    private final ErrorCode errorCode;

    protected ApiException(String message, ErrorCode errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }
}
