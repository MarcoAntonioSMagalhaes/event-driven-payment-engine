package com.payment.service.messaging;

import java.util.stream.Stream;

import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class QueuesConsumerConfiguration {

    private final AmqpAdmin amqpAdmin;


    @PostConstruct
    private void createExchange(){
        Stream.of(ConsumerQueues.values())
                .forEach(queueConsumer -> {
                    Queue queue = QueueUtils.createQueue(queueConsumer.getQueueName() + ".payment-service");
                    TopicExchange exchange = QueueUtils.createExchange(queueConsumer.getQueueName());
                    amqpAdmin.declareQueue(queue);
                    amqpAdmin.declareExchange(exchange);
                    amqpAdmin.declareBinding(QueueUtils.createBinding(queue, exchange));
                });
    }


}
