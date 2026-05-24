package com.novabank.customerservice.customer.service;

import com.novabank.customerservice.customer.dto.*;
import com.novabank.customerservice.customer.entity.*;
import com.novabank.customerservice.customer.exception.CustomerAlreadyExistsException;
import com.novabank.customerservice.customer.exception.CustomerNotFoundException;
import com.novabank.customerservice.customer.exception.InvalidKycStateTransitionException;
import com.novabank.customerservice.customer.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponse onboardCustomer(
            CustomerCreateRequest request
    ) {

        log.info(
                "Initiating customer onboarding for nationalId={}",
                request.nationalId()
        );

        validateCustomerUniqueness(request);

        Customer customer =
                Customer.builder()

                        .customerNumber(
                                generateCustomerNumber()
                        )

                        .firstName(request.firstName())

                        .lastName(request.lastName())

                        .nationalId(request.nationalId())

                        .dateOfBirth(request.dateOfBirth())

                        .email(request.email())

                        .mobileNumber(request.mobileNumber())

                        .customerStatus(
                                CustomerStatus.PENDING_KYC
                        )

                        .kycStatus(
                                KycStatus.PENDING
                        )

                        .createdAt(LocalDateTime.now())

                        .updatedAt(LocalDateTime.now())

                        .build();

        Customer savedCustomer =
                customerRepository.save(customer);

        log.info(
                "Customer onboarded successfully customerNumber={}",
                savedCustomer.getCustomerNumber()
        );

        return mapToResponse(savedCustomer);
    }

    private void validateCustomerUniqueness(
            CustomerCreateRequest request
    ) {

        if (
                customerRepository
                        .findByNationalId(
                                request.nationalId()
                        )
                        .isPresent()
        ) {

            throw new CustomerAlreadyExistsException(
                    "Customer already exists with national ID"
            );
        }

        if (
                customerRepository.existsByEmail(
                        request.email()
                )
        ) {

            throw new CustomerAlreadyExistsException(
                    "Email already registered"
            );
        }

        if (
                customerRepository.existsByMobileNumber(
                        request.mobileNumber()
                )
        ) {

            throw new CustomerAlreadyExistsException(
                    "Mobile number already registered"
            );
        }
    }

    private String generateCustomerNumber() {

        return "CUST-SG-" + System.currentTimeMillis();
    }

    private CustomerResponse mapToResponse(
            Customer customer
    ) {

        return new CustomerResponse(

                customer.getId(),

                customer.getCustomerNumber(),

                customer.getFirstName(),

                customer.getLastName(),

                customer.getEmail(),

                customer.getMobileNumber(),

                customer.getCustomerStatus(),

                customer.getKycStatus(),

                customer.getCreatedAt()
        );
    }
    
    @Transactional
    public CustomerResponse updateKycStatus(

            UUID customerId,

            KycUpdateRequest request
    ) {

        log.info(
                "Updating KYC status for customerId={}",
                customerId
        );

        Customer customer =
                customerRepository
                        .findById(customerId)

                        .orElseThrow(() ->
                                new CustomerNotFoundException(
                                        "Customer not found"
                                )
                        );

        validateKycTransition(
                customer.getKycStatus(),
                request.kycStatus()
        );

        customer.setKycStatus(
                request.kycStatus()
        );

        if (
                request.kycStatus()
                        == KycStatus.VERIFIED
        ) {

            customer.setCustomerStatus(
                    CustomerStatus.ACTIVE
            );
        }

        customer.setUpdatedAt(
                LocalDateTime.now()
        );

        Customer updatedCustomer =
                customerRepository.save(customer);

        log.info(
                "KYC updated successfully customerNumber={}",
                updatedCustomer.getCustomerNumber()
        );

        return mapToResponse(updatedCustomer);
    }

    private void validateKycTransition(

            KycStatus currentStatus,

            KycStatus newStatus
    ) {

        if (
                currentStatus == KycStatus.REJECTED
                        &&
                        newStatus == KycStatus.VERIFIED
        ) {

            throw new InvalidKycStateTransitionException(
                    "Rejected KYC cannot be verified directly"
            );
        }
    }
    public CustomerValidationResponse
    validateCustomer(UUID customerId) {

        Customer customer =
                customerRepository
                        .findById(customerId)

                        .orElseThrow(() ->
                                new CustomerNotFoundException(
                                        "Customer not found"
                                )
                        );

        return new CustomerValidationResponse(

                customer.getId(),

                customer.getCustomerNumber(),

                customer.getCustomerStatus(),

                customer.getKycStatus()
        );
    }

}