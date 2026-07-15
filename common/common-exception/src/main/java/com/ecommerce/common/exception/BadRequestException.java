package com.ecommerce.common.exception;

import com.ecommerce.common.exception.model.ErrorCode;

public class BadRequestException extends ApiException{
    public BadRequestException(String message) {
        super(message, ErrorCode.BAD_REQUEST);
    }
}
