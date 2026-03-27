package net.learningkafka.emailservice.kafka;

import lombok.extern.slf4j.Slf4j;
import net.learningkafka.basedomain.dto.OrderEvent;
import net.learningkafka.emailservice.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderConsumer {
	
	@Autowired
	private EmailService emailService;
	
	@KafkaListener(topics = "${spring.kafka.topic.name}",groupId = "${spring.kafka.consumer.group-id}")
	public void consume(OrderEvent event){
		log.info(String.format("Order Received => %s",event));
		emailService.createEmail(event);
		
	}
}
