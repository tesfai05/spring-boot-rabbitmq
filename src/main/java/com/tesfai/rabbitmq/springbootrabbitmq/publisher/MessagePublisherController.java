package com.tesfai.rabbitmq.springbootrabbitmq.publisher;

import java.time.LocalDate;
import java.util.UUID;
//
//import com.tesfai.rabbitmq.springbootrabbitmq.message.EncodePayload;
//import org.apache.commons.lang3.StringEscapeUtils;
//import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tesfai.rabbitmq.springbootrabbitmq.config.RabbitMQConfig;
import com.tesfai.rabbitmq.springbootrabbitmq.message.CustomMessaage;

@RestController
public class MessagePublisherController {
	private static final Logger logger = LoggerFactory.getLogger(MessagePublisherController.class);
	@Autowired
	private RabbitTemplate template;
	
	
	@PostMapping("/publish")
	public String publishMessage(@RequestBody CustomMessaage message) {
		logger.info("INFO : Inside controller");
		message.setMessageId(UUID.randomUUID().toString());
		message.setDateSent(LocalDate.now());
		template.convertAndSend(RabbitMQConfig.MESSAGE_EXCHANGE, RabbitMQConfig.ROUTING_KEY, message);
		return "message published successfully !!!";
		
	}

//	@PostMapping("/encode")
//	public String encode(@RequestBody EncodePayload payload){
//
//		String xml = payload.getValue();
//		String encodedXml = escapeHTML(xml);
//		return encodedXml;
//	}

//	private String escapeHTML(String input){
//		if(StringUtils.isBlank(input)){
//			return input;
//		}
//		String decoded = StringEscapeUtils.unescapeHtml3(input);
//		if(input.equalsIgnoreCase(decoded)){
//			return StringEscapeUtils.escapeHtml3(input);
//		}
//		return input;
//	}

}
