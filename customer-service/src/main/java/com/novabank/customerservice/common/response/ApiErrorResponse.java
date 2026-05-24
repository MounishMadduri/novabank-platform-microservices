package com.novabank.customerservice.common.response;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ApiErrorResponse(

        boolean success,

        String errorCode,

        String message,

        String path,

        LocalDateTime timestamp
) {
}