package com.jpmc.midascore;

import com.jpmc.midascore.domain.User;
import com.jpmc.midascore.kafka.Transaction;
import com.jpmc.midascore.repo.UserRepository;
import com.jpmc.midascore.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class TaskThreeTests {

    @Autowired
    private UserRepository users;

    @Autowired
    private TransactionService service;

    @Test
    @Transactional
    void processSampleTransactionsAndPrintWaldorf() {
        // Seed users
        var waldorf = users.save(new User("waldorf", new BigDecimal("1000.00")));
        var statler = users.save(new User("statler", new BigDecimal("500.00")));
        var beaker  = users.save(new User("beaker",  new BigDecimal("250.00")));

        // Sample transactions (id, sender, recipient, amount)
        var txs = List.of(
                new Transaction("t1","waldorf","statler", new BigDecimal("125.30")), // valid
                new Transaction("t2","statler","beaker",  new BigDecimal("50.00")),   // valid
                new Transaction("t3","waldorf","beaker",  new BigDecimal("2000.00")), // invalid (insufficient)
                new Transaction("t4","waldorf","statler", new BigDecimal("10.70")),   // valid
                new Transaction("t5","beaker","waldorf",  new BigDecimal("15.00"))    // valid
        );

        for (var t : txs) service.process(t);

        var w = users.findByExternalId("waldorf").orElseThrow();
        System.out.println("WALDORF_BAL=" + w.getBalance());

        // Simple sanity assertion (based on initial balances and valid txs)
        // Waldorf: 1000 - 125.30 - 10.70 + 15.00 = 879.00
        assertThat(w.getBalance()).isEqualByComparingTo("879.00");
    }
}
