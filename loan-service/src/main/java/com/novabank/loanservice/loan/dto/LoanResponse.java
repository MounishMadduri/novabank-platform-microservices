package com.novabank.loanservice.loan.dto;

import com.novabank.loanservice.loan.entity.LoanStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record LoanResponse(

        UUID id,

        String loanNumber,

        String customerNumber,

        BigDecimal principalAmount,

        BigDecimal interestRate,

        Integer tenureMonths,

        LoanStatus loanStatus,

        LocalDateTime createdAt
) {
}