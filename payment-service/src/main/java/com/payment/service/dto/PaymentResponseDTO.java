package com.payment.service.dto;

import java.math.BigDecimal;
import java.util.UUID;

import com.payment.service.commons.PaymentStatus;
import com.payment.service.model.Payment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PaymentResponseDTO {
    private UUID id;
    private String description;
    private BigDecimal amount;
    private BigDecimal tax;
    private BigDecimal totalAmount;
    private String idempotencyKey;
    private String paymentMethod;
    private PaymentStatus status;

    public PaymentResponseDTO(Payment payment) {
        this.id = payment.getId();
        this.description = payment.getDescription();
        this.amount = payment.getAmount();
        this.tax = payment.getTax();
        this.totalAmount = payment.getTotalAmount();
        this.idempotencyKey = payment.getIdempotencyKey();
        this.paymentMethod = payment.getPaymentMethod();
        this.status = payment.getStatus();
    }
}
