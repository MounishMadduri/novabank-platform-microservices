package com.mounish.bankingplatform.account.repository;

import com.mounish.bankingplatform.account.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {
    Optional<Account> findByCustomer_Id(UUID customerId);
}
