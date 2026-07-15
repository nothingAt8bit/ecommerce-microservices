package com.ecommerce.customerservice.customer.dto;

import com.ecommerce.customerservice.customer.Address;

public record CustomerResponse(
        String id,
        String firstname,
        String lastname,
        String email,
        Address address
) {
}
