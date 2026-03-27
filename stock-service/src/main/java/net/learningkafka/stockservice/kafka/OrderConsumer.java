package net.learningkafka.stockservice.kafka;


import lombok.extern.slf4j.Slf4j;
import net.learningkafka.basedomain.dto.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderConsumer {
	
	
	
	@KafkaListener(topics = "${spring.kafka.topic.name}",groupId = "${spring.kafka.consumer.group-id}")
	public void consume(OrderEvent event){
		log.info(String.format("Order Received => %s",event));
	}
	
	
}
