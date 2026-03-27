package net.learningkafka.stockservice.controller;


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
}
