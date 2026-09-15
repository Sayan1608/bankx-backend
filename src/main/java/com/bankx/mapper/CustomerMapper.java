package com.bankx.mapper;

import com.bankx.dto.request.CustomerRequest;
import com.bankx.dto.response.CustomerResponse;
import com.bankx.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer toEntity(CustomerRequest customerRequest){
        Customer customer = new Customer();
        customer.setFirstName(customerRequest.getFirstName());
        customer.setMiddleName(customerRequest.getMiddleName());
        customer.setLastName(customerRequest.getLastName());
        customer.setEmail(customerRequest.getEmail());
        customer.setMobileNumber(customerRequest.getMobileNumber());
        customer.setDateOfBirth(customerRequest.getDateOfBirth());
        customer.setPanNumber(customerRequest.getPanNumber());
        customer.setAadhaarNumber(customerRequest.getAadhaarNumber());
        return customer;
    }

    public CustomerResponse toResponse(Customer customer){
        CustomerResponse customerResponse = new CustomerResponse();
        customerResponse.setCustomerId(customer.getCustomerId());
        customerResponse.setFirstName(customer.getFirstName());
        customerResponse.setMiddleName(customer.getMiddleName());
        customerResponse.setLastName(customer.getLastName());
        customerResponse.setEmail(customer.getEmail());
        customerResponse.setMobileNumber(customer.getMobileNumber());
        customerResponse.setDateOfBirth(customer.getDateOfBirth());
        customerResponse.setStatus(customer.getStatus());
        customerResponse.setCreatedAt(customer.getCreatedAt());
        customerResponse.setUpdatedAt(customer.getUpdatedAt());
        return customerResponse;
    }
}
