package net.learningkafka.orderservice.proxy;


import net.learningkafka.basedomain.dto.Order;
import net.learningkafka.basedomain.dto.StockEntity;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "stock-service", url = "http://localhost:8081")
public interface StockClient {
	
	@PostMapping("/api/v1/validateAndupdate")
	ResponseEntity<StockEntity> validateAndUpdate(@RequestBody Order order);
}
