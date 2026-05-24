package com.mounish.bankingplatform.customer.dto;

import com.mounish.bankingplatform.customer.entity.CustomerStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record CustomerResponse(
        UUID id,
        String customerNumber,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        CustomerStatus status,
        LocalDateTime createdAt) {
}
