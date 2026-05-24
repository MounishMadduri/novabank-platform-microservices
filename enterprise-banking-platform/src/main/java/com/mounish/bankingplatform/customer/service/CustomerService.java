package com.mounish.bankingplatform.customer.service;

import com.mounish.bankingplatform.account.entity.Account;
import com.mounish.bankingplatform.account.repository.AccountRepository;
import com.mounish.bankingplatform.common.exception.CustomerAlreadyExistsException;
import com.mounish.bankingplatform.customer.dto.CustomerCreateRequest;
import com.mounish.bankingplatform.customer.dto.CustomerResponse;
import com.mounish.bankingplatform.customer.entity.Customer;
import com.mounish.bankingplatform.customer.entity.CustomerStatus;
import com.mounish.bankingplatform.customer.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    public CustomerResponse createCustomer(CustomerCreateRequest request){
        validateCustomer(request);
        log.info("Creating customer with email: {}",
                request.email());
        Customer customer = Customer.builder()
                .customerNumber(generateCustomerNumber())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .nationalId(request.nationalId())
                .dateOfBirth(request.dateOfBirth())
                .status(CustomerStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .build();
        Customer savedCustomer = customerRepository.save(customer);

        log.info("Customer created successfully with customer number: {}",
                savedCustomer.getCustomerNumber());

        Account account =
                Account.builder()

                        .accountNumber(
                                generateAccountNumber()
                        )

                        .customer(savedCustomer)

                        .availableBalance(BigDecimal.ZERO)

                        .ledgerBalance(BigDecimal.ZERO)

                        .active(true)

                        .createdAt(LocalDateTime.now())

                        .build();

        accountRepository.save(account);
        return mapToResponse(savedCustomer);
    }

    private void validateCustomer(CustomerCreateRequest request) {
        customerRepository.findByEmail(request.email())
                .ifPresent(customer -> {
                    throw new CustomerAlreadyExistsException("email already exists");
                });
        customerRepository.findByNationalId(request.nationalId())
                .ifPresent(customer -> {
                    throw new CustomerAlreadyExistsException("National id already exists");
                });
    }
    private String generateCustomerNumber() {

        long timestamp = System.currentTimeMillis();

        return "CUST-SG-" + timestamp; //to improve this
    }

    private String generateAccountNumber() {

        return "SG-ACC-" + System.currentTimeMillis();
    }

    private CustomerResponse mapToResponse(Customer customer){
        return new CustomerResponse(
                customer.getId(),
                customer.getCustomerNumber(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhoneNumber(),
                customer.getStatus(),
                customer.getCreatedAt()
        );
    }
}
