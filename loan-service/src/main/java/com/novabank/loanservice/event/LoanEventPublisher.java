package com.novabank.loanservice.event;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class LoanEventPublisher {
    private final KafkaTemplate<String,  LoanApprovedEvent> kafkaTemplate;

    public void publishLoanApprovedEvent( LoanApprovedEvent event) {

        log.info(
                "Publishing LoanApprovedEvent loanNumber={}",
                event.loanNumber()
        );

        kafkaTemplate.send(
                "loan-approved-topic", event
        );
    }
}
