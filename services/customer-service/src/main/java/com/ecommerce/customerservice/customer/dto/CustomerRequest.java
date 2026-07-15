package com.ecommerce.customerservice.customer.dto;

import com.ecommerce.customerservice.customer.Address;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CustomerRequest(
        @NotBlank(message = "Customer firstname is required")
        String firstname,
        @NotBlank(message = "Customer lastname is required")
        String lastname,
        @Email(message = "Customer email is not a valid address")
        @NotBlank(message = "Customer email is required")
        String email,
        Address address
) {
}
