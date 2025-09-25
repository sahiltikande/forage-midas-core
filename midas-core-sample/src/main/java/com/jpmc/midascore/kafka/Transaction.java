package com.jpmc.midascore.kafka;

import java.math.BigDecimal;

// Simple payload class to mimic Kafka message structure
public class Transaction {
    private String id;
    private String senderId;
    private String recipientId;
    private BigDecimal amount;

    public Transaction() {}

    public Transaction(String id, String senderId, String recipientId, BigDecimal amount) {
        this.id = id;
        this.senderId = senderId;
        this.recipientId = recipientId;
        this.amount = amount;
    }

    public String getId() { return id; }
    public String getSenderId() { return senderId; }
    public String getRecipientId() { return recipientId; }
    public BigDecimal getAmount() { return amount; }
}
