package com.banckapplication.DengiDay.repo;

import com.banckapplication.DengiDay.entity.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransRepo extends JpaRepository<Transactions, Long> {
    Optional<Transactions> findByIndIdempotencyKey(String idempotencyKey);
}
