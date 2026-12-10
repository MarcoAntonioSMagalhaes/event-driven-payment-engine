package com.payment.service.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.stereotype.Component;

@Component
public class QueueUtils {
    
    public static Queue createQueue(String queueName) {
        return new Queue(queueName);
    }

    public static TopicExchange createExchange(String exchangeName) {
        return new TopicExchange(exchangeName);
    }

    public static Binding createBinding(Queue queue, TopicExchange exchange) {
        return new Binding(queue.getName(), Binding.DestinationType.QUEUE, exchange.getName(), "#", null);
    }
}
