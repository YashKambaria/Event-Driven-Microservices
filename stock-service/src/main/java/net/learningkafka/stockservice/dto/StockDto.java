package net.learningkafka.stockservice.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "stocks")
@NoArgsConstructor
@AllArgsConstructor
public class StockDto {
	@Id
	private ObjectId id;
	private String name;
	private Integer qty;
	private Double price;
}
