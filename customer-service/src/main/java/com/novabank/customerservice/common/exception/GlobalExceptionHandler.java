package com.novabank.customerservice.common.exception;

import com.novabank.customerservice.common.response.ApiErrorResponse;
import com.novabank.customerservice.customer.exception.CustomerAlreadyExistsException;
import com.novabank.customerservice.customer.exception.CustomerNotFoundException;
import com.novabank.customerservice.customer.exception.InvalidKycStateTransitionException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(
            CustomerAlreadyExistsException.class
    )
    public ResponseEntity<ApiErrorResponse>
    handleCustomerAlreadyExistsException(

            CustomerAlreadyExistsException ex,

            HttpServletRequest request
    ) {

        log.error(
                "Customer onboarding failed: {}",
                ex.getMessage()
        );

        ApiErrorResponse response =
                ApiErrorResponse.builder()

                        .success(false)

                        .errorCode(
                                "CUSTOMER_ALREADY_EXISTS"
                        )

                        .message(ex.getMessage())

                        .path(
                                request.getRequestURI()
                        )

                        .timestamp(
                                LocalDateTime.now()
                        )

                        .build();

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(response);
    }

    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    public ResponseEntity<ApiErrorResponse>
    handleValidationException(

            MethodArgumentNotValidException ex,

            HttpServletRequest request
    ) {

        String errorMessage =
                ex.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage();

        ApiErrorResponse response =
                ApiErrorResponse.builder()

                        .success(false)

                        .errorCode(
                                "VALIDATION_FAILED"
                        )

                        .message(errorMessage)

                        .path(
                                request.getRequestURI()
                        )

                        .timestamp(
                                LocalDateTime.now()
                        )

                        .build();

        return ResponseEntity
                .badRequest()
                .body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse>
    handleGenericException(

            Exception ex,

            HttpServletRequest request
    ) {

        log.error(
                "Unexpected server error",
                ex
        );

        ApiErrorResponse response =
                ApiErrorResponse.builder()

                        .success(false)

                        .errorCode(
                                "INTERNAL_SERVER_ERROR"
                        )

                        .message(
                                "Unexpected server error occurred"
                        )

                        .path(
                                request.getRequestURI()
                        )

                        .timestamp(
                                LocalDateTime.now()
                        )

                        .build();

        return ResponseEntity
                .status(
                        HttpStatus.INTERNAL_SERVER_ERROR
                )
                .body(response);
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ApiErrorResponse>
    handleCustomerNotFoundException(

            CustomerNotFoundException ex,

            HttpServletRequest request
    ) {

        ApiErrorResponse response =
                ApiErrorResponse.builder()

                        .success(false)

                        .errorCode(
                                "CUSTOMER_NOT_FOUND"
                        )

                        .message(ex.getMessage())

                        .path(request.getRequestURI())

                        .timestamp(LocalDateTime.now())

                        .build();

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }
    @ExceptionHandler(
            InvalidKycStateTransitionException.class
    )
    public ResponseEntity<ApiErrorResponse>
    handleInvalidKycTransitionException(

            InvalidKycStateTransitionException ex,

            HttpServletRequest request
    ) {

        ApiErrorResponse response =
                ApiErrorResponse.builder()

                        .success(false)

                        .errorCode(
                                "INVALID_KYC_TRANSITION"
                        )

                        .message(ex.getMessage())

                        .path(request.getRequestURI())

                        .timestamp(LocalDateTime.now())

                        .build();

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(response);
    }
}