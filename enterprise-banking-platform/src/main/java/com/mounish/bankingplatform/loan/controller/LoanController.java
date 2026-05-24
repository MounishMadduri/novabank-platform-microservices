package com.mounish.bankingplatform.loan.controller;

import com.mounish.bankingplatform.common.api.GenericApiResponse;
import com.mounish.bankingplatform.loan.dto.LoanApplicationRequest;
import com.mounish.bankingplatform.loan.dto.LoanApprovalRequest;
import com.mounish.bankingplatform.loan.dto.LoanResponse;
import com.mounish.bankingplatform.loan.service.LoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping
    public ResponseEntity<GenericApiResponse<LoanResponse>> applyLoan(@Valid @RequestBody LoanApplicationRequest request){

        LoanResponse response =
                loanService.applyLoan(request);
        GenericApiResponse<LoanResponse>
                apiResponse =
                GenericApiResponse
                        .<LoanResponse>builder()

                        .success(true)

                        .message(
                                "Loan application submitted successfully"
                        )

                        .data(response)

                        .timestamp(LocalDateTime.now())

                        .build();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(apiResponse);
    }


    @PutMapping("/{loanId}/approval")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<GenericApiResponse<LoanResponse>> approveLoan(
            @PathVariable UUID loanId,
            @Valid
            @RequestBody
            LoanApprovalRequest request

    ){
        LoanResponse response = loanService.approveLoan(loanId, request);
        GenericApiResponse<LoanResponse>
                apiResponse =
                GenericApiResponse
                        .<LoanResponse>builder()

                        .success(true)

                        .message(
                                "Loan decision processed successfully"
                        )

                        .data(response)

                        .timestamp(LocalDateTime.now())

                        .build();

        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/{loanId}/disbursement")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<
            GenericApiResponse<LoanResponse>
            > disburseLoan(

            @PathVariable UUID loanId
    ) {

        LoanResponse response =
                loanService.disburseLoan(loanId);

        GenericApiResponse<LoanResponse>
                apiResponse =
                GenericApiResponse
                        .<LoanResponse>builder()

                        .success(true)

                        .message(
                                "Loan disbursed successfully"
                        )

                        .data(response)

                        .timestamp(LocalDateTime.now())

                        .build();

        return ResponseEntity.ok(apiResponse);
    }
}
