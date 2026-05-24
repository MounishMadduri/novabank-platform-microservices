package com.mounish.bankingplatform.loan.service;

import com.mounish.bankingplatform.account.entity.Account;
import com.mounish.bankingplatform.account.repository.AccountRepository;
import com.mounish.bankingplatform.common.exception.InvalidLoanStateException;
import com.mounish.bankingplatform.customer.entity.Customer;
import com.mounish.bankingplatform.customer.repository.CustomerRepository;
import com.mounish.bankingplatform.loan.dto.LoanApplicationRequest;
import com.mounish.bankingplatform.loan.dto.LoanApprovalRequest;
import com.mounish.bankingplatform.loan.dto.LoanResponse;
import com.mounish.bankingplatform.loan.entity.Loan;
import com.mounish.bankingplatform.loan.entity.LoanStatus;
import com.mounish.bankingplatform.loan.repository.LoanRepository;
import com.mounish.bankingplatform.transaction.entity.TransactionLedger;
import com.mounish.bankingplatform.transaction.entity.TransactionSource;
import com.mounish.bankingplatform.transaction.entity.TransactionType;
import com.mounish.bankingplatform.transaction.repository.TransactionLedgerRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Slf4j
@AllArgsConstructor
public class LoanService {
    private final LoanRepository loanRepository;

    private final CustomerRepository customerRepository;

    private final AccountRepository accountRepository;

    private final TransactionLedgerRepository transactionLedgerRepository;
    
    @Transactional
    public LoanResponse applyLoan(LoanApplicationRequest request){
        log.info("Processing loan for the customer-id : {}",request.customerId());
        Customer customer = customerRepository.findById(request.customerId()).orElseThrow(()-> new RuntimeException(
                "customer not found"
        ));
        Loan loan =
                Loan.builder()
                        .loanNumber(generateLoanNumber())
                        .customer(customer)
                        .principalAmount(
                                request.principalAmount()
                        )
                        .interestRate(
                                request.interestRate()
                        )
                        .tenureMonths(
                                request.tenureMonths()
                        )
                        .status(LoanStatus.APPLIED)
                        .appliedAt(LocalDateTime.now())
                        .build();
        Loan savedLoan =
                loanRepository.save(loan);
        log.info(
                "Loan application created successfully with loan number: {}",
                savedLoan.getLoanNumber()
        );

        return mapToResponse(savedLoan);
    }

    private String generateLoanNumber() {
        return "LN-SG-" + System.currentTimeMillis();

    }
    private LoanResponse mapToResponse(
            Loan loan
    ) {

        return new LoanResponse(

                loan.getId(),

                loan.getLoanNumber(),

                loan.getCustomer().getId(),

                loan.getPrincipalAmount(),

                loan.getInterestRate(),

                loan.getTenureMonths(),

                loan.getStatus(),

                loan.getAppliedAt()
        );

    }


    public LoanResponse approveLoan(UUID loanId, LoanApprovalRequest request) {
        log.info(
                "Processing loan approval for loan ID: {}",
                loanId
        );
        Loan loan =
                loanRepository.findById(loanId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Loan not found"
                                )
                        );
        validateLoanApprovalState(loan);
        if (request.approved()) {

            loan.setStatus(LoanStatus.APPROVED);

            loan.setApprovedAt(LocalDateTime.now());

            log.info(
                    "Loan approved successfully with loan number: {}",
                    loan.getLoanNumber()
            );

        } else {

            loan.setStatus(LoanStatus.REJECTED);

            log.info(
                    "Loan rejected with loan number: {}",
                    loan.getLoanNumber()
            );
        }

        Loan updatedLoan =
                loanRepository.save(loan);

        return mapToResponse(updatedLoan);
    }

    private void validateLoanApprovalState(Loan loan) {
        if (loan.getStatus() != LoanStatus.APPLIED) {

            throw new InvalidLoanStateException(
                    "Only APPLIED loans can be approved or rejected"
            );
        }
    }

    @Transactional
    public LoanResponse disburseLoan(UUID loanId){

        log.info(
                "Starting loan disbursement for loan ID: {}",
                loanId
        );
        Loan loan =
                loanRepository.findById(loanId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Loan not found"
                                )
                        );

        validateLoanDisbursementState(loan);

        log.info(
                "Customer Account id: {}",
                loan.getCustomer().getId()

        );
        Account account =
                accountRepository.findByCustomer_Id(
                        loan.getCustomer().getId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Customer account not found"
                        )
                );
        BigDecimal updatedBalance =
                account.getAvailableBalance()
                        .add(loan.getPrincipalAmount());

        account.setAvailableBalance(updatedBalance);

        account.setLedgerBalance(updatedBalance);
        
        //add to ledgerEntry for the transaction statement after account balance updated
        TransactionLedger ledgerEntry =

                TransactionLedger.builder()

                        .transactionReference(
                                generateTransactionReference()
                        )

                        .account(account)

                        .transactionType(
                                TransactionType.CREDIT
                        )

                        .transactionSource(
                                TransactionSource.LOAN_DISBURSEMENT
                        )

                        .amount(
                                loan.getPrincipalAmount()
                        )

                        .balanceAfterTransaction(
                                updatedBalance
                        )

                        .transactionTime(
                                LocalDateTime.now()
                        )

                        .remarks(
                                "Loan disbursement credited"
                        )

                        .build();

        transactionLedgerRepository.save(
                ledgerEntry
        );

        loan.setStatus(LoanStatus.DISBURSED);

        loan.setDisbursedAt(LocalDateTime.now());

        accountRepository.save(account);

        Loan updatedLoan =
                loanRepository.save(loan);
        log.info(
                "Loan disbursed successfully for loan number: {}",
                loan.getLoanNumber()
        );

        return mapToResponse(updatedLoan);
    }

    private String generateTransactionReference() {
        return "TXN-SG-" + System.currentTimeMillis();
    }

    private void validateLoanDisbursementState(
            Loan loan
    ) {

        if (loan.getStatus() != LoanStatus.APPROVED) {

            throw new InvalidLoanStateException(

                    "Only APPROVED loans can be disbursed"
            );
        }
    }

}

