package com.novabank.customerservice.customer.dto;

import com.novabank.customerservice.customer.entity.KycStatus;
import jakarta.validation.constraints.NotNull;

public record KycUpdateRequest(

        @NotNull
        KycStatus kycStatus
) {
}