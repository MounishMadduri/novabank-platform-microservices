package com.novabank.loanservice.loan.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.UUID;

public record LoanCreateRequest(

        @NotNull
        UUID customerId,

        @NotNull
        @DecimalMin("1000")
        BigDecimal principalAmount,

        @NotNull
        @DecimalMin("1")
        BigDecimal interestRate,

        @NotNull
        @Min(1)
        Integer tenureMonths
) {
}