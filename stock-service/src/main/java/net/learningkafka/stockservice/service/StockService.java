package net.learningkafka.stockservice.service;


import lombok.extern.slf4j.Slf4j;
import net.learningkafka.basedomain.dto.Order;
import net.learningkafka.stockservice.dto.StockDto;
import net.learningkafka.stockservice.repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class StockService {
	
	@Autowired
	public StockRepository stockRepository;
	
	public boolean saveProduct(StockDto product){
		try {
			if(stockRepository.findByName(product.getName())==null) {
				stockRepository.save(product);
			}
			else{
				update(product);
			}
			return true;
		}
		catch (Exception e){
			log.error(e.getMessage());
			return false;
		}
	}
	
	public boolean update(StockDto product){
		try {
			StockDto oldData = stockRepository.findByName(product.getName());
			if (product.getQty() != null && product.getQty() >= 0) {
				oldData.setQty(product.getQty());
			}
			if (product.getName() != null && !product.getName().trim().isEmpty()) {
				oldData.setName(product.getName());
			}
			if (product.getPrice() != null && product.getPrice() > 0) {
				oldData.setPrice(product.getPrice());
			}
			stockRepository.save(oldData);
			return true;
		}
		catch (Exception e){
			return false;
		}
		
	}
	
	public List<StockDto> getAll(){
		try{
			return stockRepository.findAll();
		}
		catch (Exception e){
			return new ArrayList<>();
		}
	}
	
	
	//todo -> use enum for clarifying the reason of error like product not present or less quantity or internal server error etc
	
	public StockDto validate(Order order){
		try{
			//check if the stock is present or not?
			StockDto currProductStock=stockRepository.findByName(order.getName());
			
			
			if(currProductStock.getQty()>=order.getQty()){
				//means we can place the order
				//update the stock
				currProductStock.setQty(currProductStock.getQty()-order.getQty());
				stockRepository.save(currProductStock);
				return currProductStock;
			}
			else{
				return null;
			}
		}
		catch (Exception e){
			return null;
		}
	}
	
}
