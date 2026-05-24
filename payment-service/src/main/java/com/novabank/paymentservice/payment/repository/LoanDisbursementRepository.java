package com.novabank.paymentservice.payment.repository;

import com.novabank.paymentservice.payment.entity.LoanDisbursement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LoanDisbursementRepository extends JpaRepository<LoanDisbursement, UUID> {
}
