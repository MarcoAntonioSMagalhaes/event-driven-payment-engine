package com.payment.service.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.payment.service.dto.AccountRequestDTO;
import com.payment.service.dto.PaymentRequestDTO;
import com.payment.service.service.IAccountService;
import com.payment.service.service.IPaymentService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class QueuesConsumer {

    private IPaymentService paymentService;
    private IAccountService accountService;
     
    @RabbitListener(queues = "#{T(com.payment.service.messaging.ConsumerQueues).CREATE_PAYMENT_QUEUE.queueName + '.payment-service'}")
    public void consumeCreatePaymentQueue(PaymentRequestDTO message) {
        System.out.println("Received message from create-payment-queue: " + message);
        paymentService.createPayment(message);
    }


    @RabbitListener(queues = "#{T(com.payment.service.messaging.ConsumerQueues).CREATE_ACCOUNT_QUEUE.queueName + '.payment-service'}")
    public void consumeCreateAccount(AccountRequestDTO message) {
        System.out.println("Received message from create-account-queue: " + message);
        accountService.createAccount(message);
    }

}
