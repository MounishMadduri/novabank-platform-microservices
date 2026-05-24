package com.mounish.bankingplatform.loan.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record LoanApplicationRequest(

        @NotNull(message = "Customer ID is required")
        UUID customerId,

        @NotNull(message = "Principal amount is required")
        @DecimalMin(
                value = "1000.00",
                message = "Minimum loan amount is 1000"
        )
        BigDecimal principalAmount,

        @NotNull(message = "Interest rate is required")
        BigDecimal interestRate,

        @NotNull(message = "Tenure is required")
        Integer tenureMonths
) {
}