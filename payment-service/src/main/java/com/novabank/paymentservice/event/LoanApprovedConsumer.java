package com.novabank.paymentservice.event;

import com.novabank.paymentservice.payment.entity.*;
import com.novabank.paymentservice.payment.repository.LoanDisbursementRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class LoanApprovedConsumer {

    private final LoanDisbursementRepository
            repository;

    @KafkaListener(

            topics = "loan-approved-topic",

            groupId = "payment-group"
    )
    public void consumeLoanApprovedEvent(

            LoanApprovedEvent event
    ) {

        log.info(
                "Received LoanApprovedEvent loanNumber={}",
                event.loanNumber()
        );

        LoanDisbursement disbursement =
                LoanDisbursement.builder()

                        .loanId(event.loanId())

                        .customerId(event.customerId())

                        .loanNumber(event.loanNumber())

                        .disbursedAmount(
                                event.principalAmount()
                        )

                        .paymentStatus(
                                PaymentStatus.COMPLETED
                        )

                        .disbursedAt(
                                LocalDateTime.now()
                        )

                        .build();

        repository.save(disbursement);

        log.info(
                "Loan disbursement completed loanNumber={}",
                event.loanNumber()
        );
    }
}