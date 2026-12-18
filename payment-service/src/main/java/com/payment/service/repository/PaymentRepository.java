package com.payment.service.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.payment.service.model.Payment;


public interface PaymentRepository extends JpaRepository<Payment, UUID> {
    
    Optional<Payment> findByIdempotencyKey(String idempotencyKey);
    
    List<Payment> findByAccountId(UUID accountId);

    boolean existsByIdempotencyKey(String idempotencyKey);
}
