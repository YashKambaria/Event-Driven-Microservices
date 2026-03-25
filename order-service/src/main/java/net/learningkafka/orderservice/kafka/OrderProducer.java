package net.learningkafka.orderservice.kafka;


import lombok.extern.slf4j.Slf4j;
import net.learningkafka.basedomain.dto.OrderEvent;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderProducer {
	
	private NewTopic topic;
	
	private KafkaTemplate<String, OrderEvent> kafkaTemplate;
	
	public OrderProducer(NewTopic topic, KafkaTemplate<String, OrderEvent> kafkaTemplate) {
		this.topic = topic;
		this.kafkaTemplate = kafkaTemplate;
	}
	
	
	
	public void sendMessage(OrderEvent event){
		log.info(String.format("Order Event => %s ",event.toString()));
		
		Message<OrderEvent> message= MessageBuilder.withPayload(event).setHeader(KafkaHeaders.TOPIC,topic.name()).build();
		
		kafkaTemplate.send(message);
		
	}
}
