package com.ecommerce.common.exception;

import com.ecommerce.common.exception.model.ErrorCode;

public class ConflictException extends ApiException{
    public ConflictException(String message) {
        super(message, ErrorCode.CONFLICT);
    }
}
