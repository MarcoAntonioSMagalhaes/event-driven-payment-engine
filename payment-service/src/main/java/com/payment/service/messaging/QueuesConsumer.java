package com.payment.service.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class QueuesConsumer {
     
    @RabbitListener(queues = "#{T(com.payment.service.messaging.ConsumerQueues).CREATE_PAYMENT_QUEUE.queueName + '.payment-service'}")
    public void consumeCreatePaymentQueue(String message) {
        // Process the message from the create-payment-queue
        System.out.println("Received message from create-payment-queue: " + message);
    }


    @RabbitListener(queues = "#{T(com.payment.service.messaging.ConsumerQueues).CREATE_ACCOUNT_QUEUE.queueName + '.payment-service'}")
    public void consmeCreateAccount(String message) {
        // Process the message from the create-account-queue
        System.out.println("Received message from create-account-queue: " + message);
    }

}
