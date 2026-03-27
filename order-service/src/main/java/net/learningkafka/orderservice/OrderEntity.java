package net.learningkafka.orderservice;

import lombok.Data;
import lombok.EqualsAndHashCode;
import net.learningkafka.basedomain.dto.Order;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@EqualsAndHashCode(callSuper = true)
@Document(collection = "orders")
@Data
public class OrderEntity extends Order {
	@Id
	private ObjectId id;
}
