package com.novabank.loanservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@FeignClient(name = "CUSTOMER-SERVICE")
public interface CustomerServiceClient {

    @GetMapping(
            "/api/v1/customers/{customerId}/validation"
    )
    CustomerValidationResponse validateCustomer(

            @PathVariable UUID customerId
    );
}