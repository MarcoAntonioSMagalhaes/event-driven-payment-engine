package com.payment.service.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.payment.service.model.Payment;


public interface PaymentRepository extends JpaRepository<Payment, UUID> {
    
    Payment findByIdempotencyKey(String idempotencyKey);
    
}
