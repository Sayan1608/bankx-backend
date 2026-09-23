package com.bankx.mapper;

import com.bankx.dto.request.CustomerRequest;
import com.bankx.dto.response.CustomerResponse;
import com.bankx.entity.Customer;
import com.bankx.enums.CustomerStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CustomerMapperTest {

    private final CustomerMapper customerMapper = new CustomerMapper();

    @Test
    void shouldMapCustomerRequestToEntity() {

        // Given
        CustomerRequest customerRequest = new CustomerRequest();

        customerRequest.setFirstName("Sayan");
        customerRequest.setMiddleName("Kumar");
        customerRequest.setLastName("Sengupta");
        customerRequest.setEmail("sayan@test.com");
        customerRequest.setMobileNumber("9876543210");
        customerRequest.setDateOfBirth(LocalDate.of(1996, 5, 15));
        customerRequest.setPanNumber("ABCDE1234F");
        customerRequest.setAadhaarNumber("123456789012");

        // When
        Customer customer = customerMapper.toEntity(customerRequest);

        // Then
        assertEquals(customerRequest.getFirstName(), customer.getFirstName());
        assertEquals(customerRequest.getMiddleName(), customer.getMiddleName());
        assertEquals(customerRequest.getLastName(), customer.getLastName());
        assertEquals(customerRequest.getEmail(), customer.getEmail());
        assertEquals(customerRequest.getMobileNumber(), customer.getMobileNumber());
        assertEquals(customerRequest.getDateOfBirth(), customer.getDateOfBirth());
        assertEquals(customerRequest.getPanNumber(), customer.getPanNumber());
        assertEquals(customerRequest.getAadhaarNumber(), customer.getAadhaarNumber());
    }

    @Test
    void shouldMapCustomerToCustomerResponse() {

        // Given
        Customer customer = new Customer();

        customer.setCustomerId(1L);
        customer.setFirstName("Sayan");
        customer.setMiddleName("Kumar");
        customer.setLastName("Sengupta");
        customer.setEmail("sayan@test.com");
        customer.setMobileNumber("9876543210");
        customer.setDateOfBirth(LocalDate.of(1996, 5, 15));
        customer.setPanNumber("ABCDE1234F");
        customer.setAadhaarNumber("123456789012");
        customer.setStatus(CustomerStatus.ACTIVE);

        LocalDateTime createdAt = LocalDateTime.of(2026, 9, 23, 19, 0);
        LocalDateTime updatedAt = LocalDateTime.of(2026, 9, 23, 19, 30);

        customer.setCreatedAt(createdAt);
        customer.setUpdatedAt(updatedAt);

        // When
        CustomerResponse response = customerMapper.toResponse(customer);

        // Then
        assertEquals(customer.getCustomerId(), response.getCustomerId());
        assertEquals(customer.getFirstName(), response.getFirstName());
        assertEquals(customer.getMiddleName(), response.getMiddleName());
        assertEquals(customer.getLastName(), response.getLastName());
        assertEquals(customer.getEmail(), response.getEmail());
        assertEquals(customer.getMobileNumber(), response.getMobileNumber());
        assertEquals(customer.getDateOfBirth(), response.getDateOfBirth());
        assertEquals(customer.getStatus(), response.getStatus());
        assertEquals(customer.getCreatedAt(), response.getCreatedAt());
        assertEquals(customer.getUpdatedAt(), response.getUpdatedAt());
    }


}
