package com.novabank.customerservice.customer.controller;

import com.novabank.customerservice.common.response.ApiSuccessResponse;
import com.novabank.customerservice.customer.dto.*;
import com.novabank.customerservice.customer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiSuccessResponse<CustomerResponse>
    onboardCustomer(

            @Valid
            @RequestBody
            CustomerCreateRequest request
    ) {

        CustomerResponse response =
                customerService
                        .onboardCustomer(request);

        return ApiSuccessResponse
                .<CustomerResponse>builder()

                .success(true)

                .message(
                        "Customer onboarded successfully"
                )

                .data(response)

                .timestamp(LocalDateTime.now())

                .build();
    }

    @PutMapping("/{customerId}/kyc")
    public ApiSuccessResponse<CustomerResponse>
    updateKycStatus(

            @PathVariable UUID customerId,

            @Valid
            @RequestBody
            KycUpdateRequest request
    ) {

        CustomerResponse response =
                customerService
                        .updateKycStatus(
                                customerId,
                                request
                        );

        return ApiSuccessResponse
                .<CustomerResponse>builder()

                .success(true)

                .message(
                        "KYC status updated successfully"
                )

                .data(response)

                .timestamp(LocalDateTime.now())

                .build();
    }

    @GetMapping("/{customerId}/validation")
    public CustomerValidationResponse validateCustomer(

            @PathVariable UUID customerId
    ) {

        return customerService
                .validateCustomer(customerId);
    }

    }
