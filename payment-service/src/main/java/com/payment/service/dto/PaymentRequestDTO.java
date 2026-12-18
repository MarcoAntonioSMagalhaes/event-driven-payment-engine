package com.payment.service.dto;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequestDTO {
    private String description;
    private BigDecimal amount;
    private String paymentMethod;
    private String idempotencyKey = UUID.randomUUID().toString();
    private String accountId;
}
