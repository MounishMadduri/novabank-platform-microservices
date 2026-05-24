package com.novabank.loanservice.loan.exception;

public class InvalidCustomerException
        extends RuntimeException {

    public InvalidCustomerException(
            String message
    ) {
        super(message);
    }
}