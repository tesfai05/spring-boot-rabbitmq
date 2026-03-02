package com.tesfai.rabbitmq.springbootrabbitmq.service;

import com.google.gson.Gson;
import com.tesfai.rabbitmq.springbootrabbitmq.config.RabbitMQConfig;
import com.tesfai.rabbitmq.springbootrabbitmq.controller.MessagePublisherController;
import com.tesfai.rabbitmq.springbootrabbitmq.message.CustomMessaage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageConsumer {
    private static final Logger logger = LoggerFactory.getLogger(MessagePublisherController.class);

    @RabbitListener(queues = RabbitMQConfig.MESSAGE_QUEUE)
    public void receiveMessage(CustomMessaage message) {
        logger.info("Received : {}" , new Gson().toJson(message));
    }
}
