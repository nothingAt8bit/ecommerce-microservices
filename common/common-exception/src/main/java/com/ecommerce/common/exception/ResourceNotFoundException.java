package com.ecommerce.common.exception;

import com.ecommerce.common.exception.model.ErrorCode;

public class ResourceNotFoundException extends ApiException {
    public ResourceNotFoundException(String message) {
        super(message, ErrorCode.RESOURCE_NOT_FOUND);
    }
}
