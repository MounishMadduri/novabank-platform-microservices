package com.novabank.paymentservice.event;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record LoanApprovedEvent(

        UUID loanId,

        UUID customerId,

        String loanNumber,

        BigDecimal principalAmount,

        LocalDateTime approvedAt
) {
}