package net.learningkafka.basedomain.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockEntity {
	private String name;
	private Integer qty;
	private Double price;
}
