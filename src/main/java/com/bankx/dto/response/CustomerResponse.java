package com.bankx.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.bankx.enums.CustomerStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
public class CustomerResponse {
    private Long customerId;
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String mobileNumber;
    private LocalDate dateOfBirth;
    private CustomerStatus status;

    @JsonFormat(pattern = "yyyy-MM-dd:HH-mm-ss")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd:HH-mm-ss")
    private LocalDateTime updatedAt;
}
