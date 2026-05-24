package com.mounish.bankingplatform.customer.controller;

import com.mounish.bankingplatform.common.api.GenericApiResponse;
import com.mounish.bankingplatform.customer.dto.CustomerCreateRequest;
import com.mounish.bankingplatform.customer.dto.CustomerResponse;
import com.mounish.bankingplatform.customer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RequestMapping("/api/v1/customers")
@RestController
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<GenericApiResponse<CustomerResponse>> createCustomer(@Valid @RequestBody CustomerCreateRequest request){
        CustomerResponse response = customerService.createCustomer(request);

        GenericApiResponse<CustomerResponse> apiResponse =
                GenericApiResponse.<CustomerResponse>builder()
                        .success(true)
                        .message("Customer onboarded successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build();

        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
    }
    @GetMapping("/admin/test")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> adminTest() {

        return ResponseEntity.ok(
                "Admin access successful"
        );
    }
}
