package com.ecommerce.customerservice.customer;

import com.ecommerce.common.exception.ConflictException;
import com.ecommerce.common.exception.ResourceNotFoundException;
import com.ecommerce.customerservice.customer.dto.CustomerRequest;
import com.ecommerce.customerservice.customer.dto.CustomerResponse;
import com.ecommerce.customerservice.customer.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponse createCustomer(CustomerRequest request) {

        if (customerRepository.existsByEmail(request.email())) {
            throw new ConflictException("Email already in use");
        }

        Customer customer = CustomerMapper.toCustomer(request);
        Customer savedCustomer = customerRepository.save(customer);
        return CustomerMapper.toCustomerResponse(savedCustomer);
    }

    public List<CustomerResponse> getAllCustomer() {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream()
                .map(CustomerMapper::toCustomerResponse)
                .toList();
    }

    public CustomerResponse getUserById(String id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Customer not found with id: " + id)
                );
        return CustomerMapper.toCustomerResponse(customer);
    }

    public CustomerResponse updateCustomer(String id, CustomerRequest request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found with id: " + id)
                );
        customer.setFirstname(request.firstname());
        customer.setLastname(request.lastname());
        customer.setEmail(request.email());
        customer.setAddress(request.address());

        Customer savedCustomer = customerRepository.save(customer);
        return CustomerMapper.toCustomerResponse(savedCustomer);
    }

    public void deleteCustomer(String id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found with id: " + id)
                );
        customerRepository.delete(customer);
    }
}
