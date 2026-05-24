package com.novabank.loanservice.client;

public record CustomerValidationResponse(

        String customerNumber,

        String customerStatus,

        String kycStatus
) {
}