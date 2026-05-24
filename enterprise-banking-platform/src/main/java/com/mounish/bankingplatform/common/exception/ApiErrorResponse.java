package com.mounish.bankingplatform.common.exception;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ApiErrorResponse {

    private boolean success;

    private String errorCode;

    private String message;

    private LocalDateTime timestamp;

    private String path;
}