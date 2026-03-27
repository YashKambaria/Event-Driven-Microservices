package net.learningkafka.stockservice.dto;


import lombok.Data;
import lombok.EqualsAndHashCode;
import net.learningkafka.basedomain.dto.StockEntity;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@EqualsAndHashCode(callSuper = true)
@Document(collection = "stocks")
@Data
public class StockDto extends StockEntity{
	@Id
	private ObjectId id;
}
