package com.novabank.loanservice.loan.service;

import com.novabank.loanservice.client.*;
import com.novabank.loanservice.event.LoanApprovedEvent;
import com.novabank.loanservice.event.LoanEventPublisher;
import com.novabank.loanservice.loan.dto.*;
import com.novabank.loanservice.loan.entity.*;
import com.novabank.loanservice.loan.exception.InvalidCustomerException;
import com.novabank.loanservice.loan.repository.LoanRepository;
import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class LoanService {

    private final LoanRepository loanRepository;

    private final CustomerServiceClient
            customerServiceClient;

    private final LoanEventPublisher
            loanEventPublisher;

    @CircuitBreaker(
            name = "customerService",
            fallbackMethod = "customerServiceFallback"
    )
    public LoanResponse applyLoan(
            LoanCreateRequest request
    ) {

        log.info(
                "Initiating loan application customerId={}",
                request.customerId()
        );

        CustomerValidationResponse customer;
        try {
            customer = customerServiceClient
                    .validateCustomer(
                            request.customerId()
                    );
        } catch (FeignException.NotFound ex) {
            throw new InvalidCustomerException("customer not found");
        } catch (FeignException ex) {
            throw new InvalidCustomerException("unable to validate customer");
        };


        validateCustomerEligibility(customer);

        Loan loan =
                Loan.builder()

                        .customerId(
                                request.customerId()
                        )
                        .customerNumber(
                                customer.customerNumber()
                        )

                        .loanNumber(
                                generateLoanNumber()
                        )

                        .principalAmount(
                                request.principalAmount()
                        )

                        .interestRate(
                                request.interestRate()
                        )

                        .tenureMonths(
                                request.tenureMonths()
                        )

                        .loanStatus(
                                LoanStatus.APPLIED
                        )

                        .createdAt(
                                LocalDateTime.now()
                        )

                        .build();

        Loan savedLoan =
                loanRepository.save(loan);

        log.info(
                "Loan application created loanNumber={}",
                savedLoan.getLoanNumber()
        );

        //for kafka event sending for consumers to use it
        LoanApprovedEvent event =
                new LoanApprovedEvent(

                        savedLoan.getId(),

                        savedLoan.getCustomerId(),

                        savedLoan.getLoanNumber(),

                        savedLoan.getPrincipalAmount(),

                        LocalDateTime.now()
                );

        loanEventPublisher
                .publishLoanApprovedEvent(event);

        return mapToResponse(savedLoan);
    }

    private void validateCustomerEligibility(

            CustomerValidationResponse customer
    ) {

        if (
                !customer.customerStatus()
                        .equals("ACTIVE")
        ) {

            throw new InvalidCustomerException(
                    "Customer is not ACTIVE"
            );
        }

        if (
                !customer.kycStatus()
                        .equals("VERIFIED")
        ) {

            throw new InvalidCustomerException(
                    "Customer KYC not VERIFIED"
            );
        }
    }

    private String generateLoanNumber() {

        return "LOAN-SG-" +
                System.currentTimeMillis();
    }

    private LoanResponse mapToResponse(
            Loan loan
    ) {

        return new LoanResponse(

                loan.getId(),

                loan.getLoanNumber(),

                loan.getCustomerNumber(),

                loan.getPrincipalAmount(),

                loan.getInterestRate(),

                loan.getTenureMonths(),

                loan.getLoanStatus(),

                loan.getCreatedAt()
        );
    }
    public LoanResponse customerServiceFallback(

            LoanCreateRequest request,

            Exception ex
    ) {

        log.error(
                "Customer service unavailable for customerId={}",
                request.customerId()
        );

        throw new InvalidCustomerException(

                "Customer validation service currently unavailable. Please retry later."
        );
    }
}