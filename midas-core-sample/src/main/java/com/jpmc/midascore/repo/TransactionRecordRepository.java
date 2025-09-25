package com.jpmc.midascore.repo;

import com.jpmc.midascore.domain.TransactionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TransactionRecordRepository extends JpaRepository<TransactionRecord, Long> {
    Optional<TransactionRecord> findByExternalTxnId(String externalTxnId);
}
