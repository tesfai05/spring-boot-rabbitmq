package com.tesfai.rabbitmq.springbootrabbitmq.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
//
//import com.tesfai.rabbitmq.springbootrabbitmq.message.EncodePayload;
//import org.apache.commons.lang3.StringEscapeUtils;
//import org.apache.commons.lang3.StringUtils;
import com.tesfai.rabbitmq.springbootrabbitmq.service.MessageConsumer;
import com.tesfai.rabbitmq.springbootrabbitmq.service.MessageProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tesfai.rabbitmq.springbootrabbitmq.message.CustomMessaage;

@RestController
public class MessagePublisherController {
	private static final Logger logger = LoggerFactory.getLogger(MessagePublisherController.class);
	@Autowired
	private MessageProducer producer;
	
	@PostMapping("/publish")
	public String publishMessage(@RequestBody CustomMessaage message) {
		logger.info("INFO : Inside controller - Producer");
		message.setMessageId(UUID.randomUUID().toString());

		LocalDate date = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		String str = date.format(formatter);
		message.setDateSent(str);
		producer.sendMessage(message);
		return "message published successfully !!!";
	}


}
