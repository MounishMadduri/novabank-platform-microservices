package com.mounish.bankingplatform.loan.dto;

import jakarta.validation.constraints.NotNull;

public record LoanApprovalRequest(
        @NotNull(message = "Approval decision is required")
        Boolean approved
) {
}
