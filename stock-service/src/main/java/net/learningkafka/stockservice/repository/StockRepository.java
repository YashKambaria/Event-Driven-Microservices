package net.learningkafka.stockservice.repository;


import net.learningkafka.stockservice.dto.StockDto;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StockRepository extends MongoRepository<StockDto, ObjectId>{
	StockDto findByName(String name);
}
