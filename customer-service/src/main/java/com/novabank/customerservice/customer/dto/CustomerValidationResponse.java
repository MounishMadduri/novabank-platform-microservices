package com.novabank.customerservice.customer.dto;

import com.novabank.customerservice.customer.entity.CustomerStatus;
import com.novabank.customerservice.customer.entity.KycStatus;

import java.util.UUID;

public record CustomerValidationResponse(

        UUID customerId,

        String customerNumber,

        CustomerStatus customerStatus,

        KycStatus kycStatus
) {
}