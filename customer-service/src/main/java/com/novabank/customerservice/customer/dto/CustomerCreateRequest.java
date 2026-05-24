package com.novabank.customerservice.customer.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CustomerCreateRequest(

        @NotBlank
        String firstName,

        @NotBlank
        String lastName,

        @NotBlank
        String nationalId,

        @NotNull
        LocalDate dateOfBirth,

        @Email
        @NotBlank
        String email,

        @NotBlank
        String mobileNumber
) {
}