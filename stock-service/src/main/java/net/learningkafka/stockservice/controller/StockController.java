package net.learningkafka.stockservice.controller;


import net.learningkafka.basedomain.dto.Order;
import net.learningkafka.basedomain.dto.StockEntity;
import net.learningkafka.stockservice.dto.StockDto;
import net.learningkafka.stockservice.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class StockController {
	
	@Autowired
	public StockService stockService;


	//adding the stock is the task here
	
	@PostMapping("/add")
	public ResponseEntity<?> addProduct(@RequestBody StockDto product){
		boolean isDone=stockService.saveProduct(product);
		if(isDone){
			return ResponseEntity.ok(product);
		}
		else{
			return ResponseEntity.badRequest().build();
		}
	}
	
	@PatchMapping("/update")
	public ResponseEntity<?> updateProduct(@RequestBody StockDto product){
		boolean isDone=stockService.update(product);
		if(isDone){
			return ResponseEntity.ok(product);
		}
		else{
			return ResponseEntity.badRequest().build();
		}
	}
	
	@GetMapping("/getAllProducts")
	public ResponseEntity<?> getAll(){
		List<StockDto> all = stockService.getAll();
		
		if(all.isEmpty()){
			return ResponseEntity.notFound().build();
		}
		else{
			return ResponseEntity.ok(all);
		}
	}
	
	@PostMapping("/validateAndupdate")
	public ResponseEntity<StockEntity> validateAndUpdate(@RequestBody Order order){
		//handle the endpoint here not writing the logic here
		//order preprosseing is not done and handled yer like trim the space or handling hte special characters which can do suspicious actions....
		
		
		StockEntity product=stockService.validate(order);
		if(product==null){
			return ResponseEntity.badRequest().build();
		}
		else{
			return ResponseEntity.ok(product);
		}
	}
}
