package net.learningkafka.orderservice.service;


import lombok.extern.slf4j.Slf4j;
import net.learningkafka.basedomain.dto.Order;
import net.learningkafka.orderservice.OrderEntity;
import net.learningkafka.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderService {
	
	@Autowired
	private OrderRepository orderRepository;
	
	
	public boolean save(Order order){
		
		try {
			OrderEntity orderEntity=new OrderEntity();
			orderEntity.setEmail(order.getEmail());
			orderEntity.setName(order.getName());
			orderEntity.setQty(order.getQty());
			orderEntity.setTotalPrice(order.getTotalPrice());
			orderRepository.save(orderEntity);
			return true;
		}
		catch (Exception e){
			log.error(e.getMessage());
			return false;
		}
		
	}
}
