package com.tesfai.rabbitmq.springbootrabbitmq.service;

import com.tesfai.rabbitmq.springbootrabbitmq.config.RabbitMQConfig;
import com.tesfai.rabbitmq.springbootrabbitmq.message.CustomMessaage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {

    @Autowired
    private RabbitTemplate template;

    public void sendMessage(CustomMessaage message) {
        template.convertAndSend(
                RabbitMQConfig.MESSAGE_EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                message
        );
    }
}
