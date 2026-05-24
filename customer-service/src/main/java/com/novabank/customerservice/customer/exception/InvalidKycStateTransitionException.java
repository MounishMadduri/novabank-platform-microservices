package com.novabank.customerservice.customer.exception;

public class InvalidKycStateTransitionException
        extends RuntimeException {

    public InvalidKycStateTransitionException(
            String message
    ) {
        super(message);
    }
}