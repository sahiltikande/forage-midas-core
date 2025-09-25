package com.jpmc.midascore.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "transactions")
public class TransactionRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id")
    private User sender;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "recipient_id")
    private User recipient;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(nullable = false, unique = true)
    private String externalTxnId;

    public TransactionRecord() {}

    public TransactionRecord(User sender, User recipient, BigDecimal amount, String externalTxnId) {
        this.sender = sender;
        this.recipient = recipient;
        this.amount = amount;
        this.externalTxnId = externalTxnId;
    }

    public Long getId() { return id; }
    public User getSender() { return sender; }
    public User getRecipient() { return recipient; }
    public java.math.BigDecimal getAmount() { return amount; }
    public Instant getCreatedAt() { return createdAt; }
    public String getExternalTxnId() { return externalTxnId; }
}
