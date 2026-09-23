package com.bankx.service.impl;

import com.bankx.dto.request.CustomerRequest;
import com.bankx.dto.response.CustomerResponse;
import com.bankx.entity.Customer;
import com.bankx.enums.CustomerStatus;
import com.bankx.exception.CustomerAlreadyExistsException;
import com.bankx.exception.CustomerNotFoundException;
import com.bankx.mapper.CustomerMapper;
import com.bankx.repository.CustomerRepository;
import com.bankx.service.CustomerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    private final CustomerMapper customerMapper;
    private final CustomerRepository customerRepository;

    @Transactional
    public CustomerResponse registerCustomer(CustomerRequest customerRequest){
        // register customer logic

        // 1. Validate uniqueness of customer identifiers

        if(customerRepository.existsByEmail(customerRequest.getEmail())){
            throw new CustomerAlreadyExistsException("Customer already exists with the provided email.");
        }

        if (customerRepository.existsByMobileNumber(customerRequest.getMobileNumber())) {
            throw new CustomerAlreadyExistsException(
                    "Customer already exists with the provided mobile number."
            );
        }

        if (customerRepository.existsByPanNumber(customerRequest.getPanNumber())) {
            throw new CustomerAlreadyExistsException(
                    "Customer already exists with the provided PAN number."
            );
        }

        if (customerRepository.existsByAadhaarNumber(customerRequest.getAadhaarNumber())) {
            throw new CustomerAlreadyExistsException(
                    "Customer already exists with the provided Aadhaar number."
            );
        }
        // 2) Convert the customer request to customer entity

        Customer customer = customerMapper.toEntity(customerRequest);
        // 3) Activate the customer status to ACTIVE
        customer.setStatus(CustomerStatus.ACTIVE);

        // 4) Save the Customer to db
        Customer customerSaved = customerRepository.saveAndFlush(customer);

        log.info("Customer saved : {}", customerSaved);

        // 5) Convert the persisted customer entity object to customer response and return
        log.info("Customer entity before creating response: {}", customerSaved);
        return customerMapper.toResponse(customerSaved);
    }

    @Override
    public CustomerResponse getCustomerById(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + customerId));
        return customerMapper.toResponse(customer);
    }
}
