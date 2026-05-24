package com.mounish.bankingplatform.transaction.repository;

import com.mounish.bankingplatform.transaction.entity.TransactionLedger;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransactionLedgerRepository extends JpaRepository<TransactionLedger, UUID> {
}
