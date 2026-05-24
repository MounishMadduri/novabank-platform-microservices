package com.novabank.loanservice.loan.repository;

import com.novabank.loanservice.loan.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LoanRepository
        extends JpaRepository<Loan, UUID> {
}