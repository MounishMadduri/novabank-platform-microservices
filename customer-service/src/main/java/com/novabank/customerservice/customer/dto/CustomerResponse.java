package com.novabank.customerservice.customer.dto;

import com.novabank.customerservice.customer.entity.CustomerStatus;
import com.novabank.customerservice.customer.entity.KycStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record CustomerResponse(

        UUID id,

        String customerNumber,

        String firstName,

        String lastName,

        String email,

        String mobileNumber,

        CustomerStatus customerStatus,

        KycStatus kycStatus,

        LocalDateTime createdAt
) {
}