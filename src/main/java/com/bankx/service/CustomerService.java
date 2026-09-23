package com.bankx.service;

import com.bankx.dto.request.CustomerRequest;
import com.bankx.dto.response.CustomerResponse;

public interface CustomerService {
    CustomerResponse registerCustomer(CustomerRequest customerRequest);
    CustomerResponse getCustomerById(Long customerId);
}
