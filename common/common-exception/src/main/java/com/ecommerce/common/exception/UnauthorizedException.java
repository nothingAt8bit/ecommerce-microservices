package com.ecommerce.common.exception;

import com.ecommerce.common.exception.model.ErrorCode;

public class UnauthorizedException extends ApiException {
    public UnauthorizedException(String message) {
        super(message, ErrorCode.UNAUTHORIZED);
    }
}
