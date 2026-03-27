package net.learningkafka.orderservice.controller;


import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import net.learningkafka.basedomain.dto.Order;
import net.learningkafka.basedomain.dto.OrderEvent;
import net.learningkafka.basedomain.dto.StockEntity;
import net.learningkafka.orderservice.kafka.OrderProducer;
import net.learningkafka.orderservice.proxy.StockClient;
import net.learningkafka.orderservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1")
@Slf4j
public class OrderController {
	
	private final OrderProducer orderProducer;
	
	private final StockClient stockClient;
	
	private final OrderService orderService;
	
	public OrderController(OrderProducer orderProducer, StockClient stockClient, OrderService orderService) {
		this.orderProducer = orderProducer;
		this.stockClient = stockClient;
		this.orderService = orderService;
	}
	
	@PostMapping("/orders")
	public String placeOrder(@RequestBody Order order){
		
		try{
			
			ResponseEntity<StockEntity> validated=stockClient.validateAndUpdate(order);
			//perform the task man
			//place the order and save to mongodb
			// invoke kafka here
			
			Double price = validated.getBody().getPrice();
			Double totalPrice = price * order.getQty();
			order.setTotalPrice(totalPrice);
			
			orderService.save(order);
			
			
			OrderEvent orderEvent = new OrderEvent();
			orderEvent.setStatus("PENDING");
			orderEvent.setMessage("order status is pending ");
			orderEvent.setOrder(order);
			
			orderProducer.sendMessage(orderEvent);
			return "Order placed Succesfully";
		}
		catch (FeignException.BadRequest ex){
			log.error(ex.getMessage());
			return "Failed to place the order - stock not available";
		}
		catch (FeignException ex){
			return "Something went wrong while placing order";
		}
		
	}
}
