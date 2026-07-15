package com.ecommerce.common.exception;

import com.ecommerce.common.exception.model.ErrorCode;

public class ForbiddenException extends ApiException{
    public ForbiddenException(String message) {
        super(message, ErrorCode.FORBIDDEN);
    }
}
