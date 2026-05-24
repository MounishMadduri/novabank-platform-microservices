package com.mounish.bankingplatform.security.controller;

import com.mounish.bankingplatform.common.api.GenericApiResponse;
import com.mounish.bankingplatform.security.dto.LoginRequest;
import com.mounish.bankingplatform.security.dto.LoginResponse;
import com.mounish.bankingplatform.security.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<GenericApiResponse<LoginResponse>>
    login(
            @Valid @RequestBody LoginRequest request
    ) {

        LoginResponse response =
                authenticationService.login(request);

        GenericApiResponse<LoginResponse> apiResponse =
                GenericApiResponse.<LoginResponse>builder()
                        .success(true)
                        .message("Login successful")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build();

        return ResponseEntity.ok(apiResponse);
    }
}