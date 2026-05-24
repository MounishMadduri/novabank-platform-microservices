package com.mounish.bankingplatform.loan.dto;

import com.mounish.bankingplatform.loan.entity.LoanStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record LoanResponse(

        UUID id,

        String loanNumber,

        UUID customerId,

        BigDecimal principalAmount,

        BigDecimal interestRate,

        Integer tenureMonths,

        LoanStatus status,

        LocalDateTime appliedAt
) {
}