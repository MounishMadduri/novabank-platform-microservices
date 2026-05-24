package com.novabank.customerservice.common.response;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ApiSuccessResponse<T>(

        boolean success,

        String message,

        T data,

        LocalDateTime timestamp
) {
}