package com.payment.service.messaging;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ConsumerQueues {
    CREATE_PAYMENT_QUEUE("create-payment-queue"),
    CREATE_ACCOUNT_QUEUE("create-account-queue"),
    UPDATE_ACCOUNT_QUEUE("update-account-queue");

    private final String queueName;
}
