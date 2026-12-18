package com.payment.service.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

import com.payment.service.commons.PaymentStatus;
import com.payment.service.dto.PaymentRequestDTO;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;



@Entity
@Builder
@AllArgsConstructor
@Getter
@Setter
public class Payment {

    private UUID id;
    private String description;
    private BigDecimal amount;
    private BigDecimal tax;
    private BigDecimal totalAmount;
    private String paymentMethod;
    private String idempotencyKey;
    private PaymentStatus status;

    public Payment(PaymentRequestDTO paymentDTO) {
        this.id = UUID.randomUUID();
        this.description = paymentDTO.getDescription();
        this.paymentMethod = paymentDTO.getPaymentMethod();
        this.amount = paymentDTO.getAmount();
        this.idempotencyKey = paymentDTO.getIdempotencyKey();
        this.status = PaymentStatus.PENDING;
    }

}
