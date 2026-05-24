package com.novabank.loanservice.loan.controller;

import com.novabank.loanservice.loan.dto.*;
import com.novabank.loanservice.loan.service.LoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanResponse applyLoan(

            @Valid
            @RequestBody
            LoanCreateRequest request
    ) {

        return loanService
                .applyLoan(request);
    }
}