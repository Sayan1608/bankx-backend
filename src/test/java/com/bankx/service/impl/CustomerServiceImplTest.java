package com.bankx.service.impl;

import com.bankx.dto.request.CustomerRequest;
import com.bankx.dto.response.CustomerResponse;
import com.bankx.entity.Customer;
import com.bankx.enums.CustomerStatus;
import com.bankx.exception.CustomerAlreadyExistsException;
import com.bankx.exception.CustomerNotFoundException;
import com.bankx.mapper.CustomerMapper;
import com.bankx.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {
    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private CustomerMapper customerMapper;

    @InjectMocks
    private CustomerServiceImpl customerService;

    @Test
    void shouldReturnCustomerWhenCustomerExists() {

        // Given
        Long customerId = 1L;
        Customer customer = new Customer();
        CustomerResponse customerResponse = new CustomerResponse();

        when(customerRepository.findById(customerId))
                .thenReturn(Optional.of(customer));

        when(customerMapper.toResponse(customer))
                .thenReturn(customerResponse);

        // When
        CustomerResponse result = customerService.getCustomerById(customerId);

        // Then
        assertSame(customerResponse, result);
    }

    @Test
    void shouldThrowCustomerNotFoundExceptionWhenCustomerDoesNotExist() {

        // Given
        Long customerId = 999L;

        when(customerRepository.findById(customerId))
                .thenReturn(Optional.empty());

        // When & Then
        CustomerNotFoundException exception = assertThrows(
                CustomerNotFoundException.class,
                () -> customerService.getCustomerById(customerId)
        );

        assertEquals(
                "Customer not found with id: " + customerId,
                exception.getMessage()
        );
    }

    @Test
    void shouldRegisterCustomerSuccessfully() {

        // Given
        CustomerRequest customerRequest = new CustomerRequest();

        customerRequest.setFirstName("Sayan");
        customerRequest.setLastName("Sengupta");
        customerRequest.setEmail("sayan@test.com");
        customerRequest.setMobileNumber("9876543210");
        customerRequest.setDateOfBirth(LocalDate.of(1996, 5, 15));
        customerRequest.setPanNumber("ABCDE1234F");
        customerRequest.setAadhaarNumber("123456789012");

        Customer customer = new Customer();
        CustomerResponse customerResponse = new CustomerResponse();

        when(customerRepository.existsByEmail(customerRequest.getEmail()))
                .thenReturn(false);

        when(customerRepository.existsByMobileNumber(customerRequest.getMobileNumber()))
                .thenReturn(false);

        when(customerRepository.existsByPanNumber(customerRequest.getPanNumber()))
                .thenReturn(false);

        when(customerRepository.existsByAadhaarNumber(customerRequest.getAadhaarNumber()))
                .thenReturn(false);

        when(customerMapper.toEntity(customerRequest))
                .thenReturn(customer);

        when(customerRepository.saveAndFlush(customer))
                .thenReturn(customer);

        when(customerMapper.toResponse(customer))
                .thenReturn(customerResponse);

        // When
        CustomerResponse result =
                customerService.registerCustomer(customerRequest);

        // Then
        assertSame(customerResponse, result);
        assertEquals(CustomerStatus.ACTIVE, customer.getStatus());

        verify(customerRepository).existsByEmail(customerRequest.getEmail());
        verify(customerRepository).existsByMobileNumber(customerRequest.getMobileNumber());
        verify(customerRepository).existsByPanNumber(customerRequest.getPanNumber());
        verify(customerRepository).existsByAadhaarNumber(customerRequest.getAadhaarNumber());

        verify(customerMapper).toEntity(customerRequest);
        verify(customerRepository).saveAndFlush(customer);
        verify(customerMapper).toResponse(customer);
    }

    @Test
    void shouldThrowCustomerAlreadyExistsExceptionWhenEmailAlreadyExists() {

        // Given
        CustomerRequest customerRequest = new CustomerRequest();

        customerRequest.setEmail("sayan@test.com");

        when(customerRepository.existsByEmail(customerRequest.getEmail()))
                .thenReturn(true);

        // When & Then
        CustomerAlreadyExistsException exception = assertThrows(
                CustomerAlreadyExistsException.class,
                () -> customerService.registerCustomer(customerRequest)
        );

        assertEquals(
                "Customer already exists with the provided email.",
                exception.getMessage()
        );

        verify(customerRepository).existsByEmail(customerRequest.getEmail());

        verify(customerRepository, never())
                .existsByMobileNumber(anyString());

        verify(customerRepository, never())
                .existsByPanNumber(anyString());

        verify(customerRepository, never())
                .existsByAadhaarNumber(anyString());

        verifyNoInteractions(customerMapper);
    }

    @Test
    void shouldThrowCustomerAlreadyExistsExceptionWhenMobileNumberAlreadyExists() {

        // Given
        CustomerRequest customerRequest = createValidCustomerRequest();

        when(customerRepository.existsByEmail(customerRequest.getEmail()))
                .thenReturn(false);

        when(customerRepository.existsByMobileNumber(customerRequest.getMobileNumber()))
                .thenReturn(true);

        // When & Then
        CustomerAlreadyExistsException exception = assertThrows(
                CustomerAlreadyExistsException.class,
                () -> customerService.registerCustomer(customerRequest)
        );

        assertEquals(
                "Customer already exists with the provided mobile number.",
                exception.getMessage()
        );

        verify(customerRepository).existsByEmail(customerRequest.getEmail());
        verify(customerRepository).existsByMobileNumber(customerRequest.getMobileNumber());

        verify(customerRepository, never()).existsByPanNumber(anyString());
        verify(customerRepository, never()).existsByAadhaarNumber(anyString());
        verifyNoInteractions(customerMapper);
    }

    @Test
    void shouldThrowCustomerAlreadyExistsExceptionWhenPanAlreadyExists() {

        // Given
        CustomerRequest customerRequest = createValidCustomerRequest();

        when(customerRepository.existsByEmail(customerRequest.getEmail()))
                .thenReturn(false);

        when(customerRepository.existsByMobileNumber(customerRequest.getMobileNumber()))
                .thenReturn(false);

        when(customerRepository.existsByPanNumber(customerRequest.getPanNumber()))
                .thenReturn(true);

        // When & Then
        CustomerAlreadyExistsException exception = assertThrows(
                CustomerAlreadyExistsException.class,
                () -> customerService.registerCustomer(customerRequest)
        );

        assertEquals(
                "Customer already exists with the provided PAN number.",
                exception.getMessage()
        );

        verify(customerRepository).existsByEmail(customerRequest.getEmail());
        verify(customerRepository).existsByMobileNumber(customerRequest.getMobileNumber());
        verify(customerRepository).existsByPanNumber(customerRequest.getPanNumber());

        verify(customerRepository, never()).existsByAadhaarNumber(anyString());
        verifyNoInteractions(customerMapper);
    }

    @Test
    void shouldThrowCustomerAlreadyExistsExceptionWhenAadhaarAlreadyExists() {

        // Given
        CustomerRequest customerRequest = createValidCustomerRequest();

        when(customerRepository.existsByEmail(customerRequest.getEmail()))
                .thenReturn(false);

        when(customerRepository.existsByMobileNumber(customerRequest.getMobileNumber()))
                .thenReturn(false);

        when(customerRepository.existsByPanNumber(customerRequest.getPanNumber()))
                .thenReturn(false);

        when(customerRepository.existsByAadhaarNumber(customerRequest.getAadhaarNumber()))
                .thenReturn(true);

        // When & Then
        CustomerAlreadyExistsException exception = assertThrows(
                CustomerAlreadyExistsException.class,
                () -> customerService.registerCustomer(customerRequest)
        );

        assertEquals(
                "Customer already exists with the provided Aadhaar number.",
                exception.getMessage()
        );

        verify(customerRepository).existsByEmail(customerRequest.getEmail());
        verify(customerRepository).existsByMobileNumber(customerRequest.getMobileNumber());
        verify(customerRepository).existsByPanNumber(customerRequest.getPanNumber());
        verify(customerRepository).existsByAadhaarNumber(customerRequest.getAadhaarNumber());

        verifyNoInteractions(customerMapper);
    }

    private CustomerRequest createValidCustomerRequest() {

        CustomerRequest customerRequest = new CustomerRequest();

        customerRequest.setFirstName("Sayan");
        customerRequest.setLastName("Sengupta");
        customerRequest.setEmail("sayan@test.com");
        customerRequest.setMobileNumber("9876543210");
        customerRequest.setDateOfBirth(LocalDate.of(1996, 5, 15));
        customerRequest.setPanNumber("ABCDE1234F");
        customerRequest.setAadhaarNumber("123456789012");

        return customerRequest;
    }
}