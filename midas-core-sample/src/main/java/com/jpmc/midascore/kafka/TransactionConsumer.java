package com.jpmc.midascore.kafka;

import com.jpmc.midascore.service.TransactionService;
import org.springframework.stereotype.Component;

// Simple stub to show how a Kafka listener would call the service.
// In this sample project we won't wire actual Kafka.
@Component
public class TransactionConsumer {
    private final TransactionService service;

    public TransactionConsumer(TransactionService service) {
        this.service = service;
    }

    public void onMessage(Transaction t) {
        service.process(t);
    }
}
