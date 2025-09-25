package com.jpmc.midascore.service;

import com.jpmc.midascore.domain.TransactionRecord;
import com.jpmc.midascore.domain.User;
import com.jpmc.midascore.kafka.Transaction;
import com.jpmc.midascore.repo.TransactionRecordRepository;
import com.jpmc.midascore.repo.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransactionService {
    private final UserRepository users;
    private final TransactionRecordRepository txns;

    public TransactionService(UserRepository users, TransactionRecordRepository txns) {
        this.users = users;
        this.txns = txns;
    }

    @Transactional
    public boolean process(Transaction t) {
        if (t == null) return false;

        if (t.getId() != null && txns.findByExternalTxnId(t.getId()).isPresent()) {
            return true;
        }

        var senderOpt = users.findByExternalId(t.getSenderId());
        var recipientOpt = users.findByExternalId(t.getRecipientId());
        if (senderOpt.isEmpty() || recipientOpt.isEmpty()) return false;

        User sender = senderOpt.get();
        User recipient = recipientOpt.get();

        BigDecimal amt = t.getAmount();
        if (amt == null || amt.signum() <= 0) return false;
        if (sender.getBalance().compareTo(amt) < 0) return false;

        sender.setBalance(sender.getBalance().subtract(amt));
        recipient.setBalance(recipient.getBalance().add(amt));

        txns.save(new TransactionRecord(sender, recipient, amt,
                t.getId() == null ? "no-id:" + System.nanoTime() : t.getId()));
        users.save(sender);
        users.save(recipient);
        return true;
    }
}
