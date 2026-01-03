package com.rabbitmq.rabbitmq.consumer;

import com.rabbitmq.rabbitmq.config.MessagingConfig;
import com.rabbitmq.rabbitmq.dto.OrderStatus;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class User {

    @RabbitListener(queues = MessagingConfig.QUEUE)
    public void consumeMessageFromQueue(OrderStatus orderStatus) {
        System.out.println("Message was received " + orderStatus);

    }
}
