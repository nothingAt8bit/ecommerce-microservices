package com.ecommerce.customerservice.customer.mapper;

import com.ecommerce.customerservice.customer.Customer;
import com.ecommerce.customerservice.customer.dto.CustomerRequest;
import com.ecommerce.customerservice.customer.dto.CustomerResponse;

public class CustomerMapper {

    public static Customer toCustomer(CustomerRequest request) {
        if (request == null) {
            return null;
        }
        return Customer.builder()
                .firstname(request.firstname())
                .lastname(request.lastname())
                .email(request.email())
                .address(request.address())
                .build();
    }

    public static CustomerResponse toCustomerResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFirstname(),
                customer.getLastname(),
                customer.getEmail(),
                customer.getAddress()
        );
    }
}
