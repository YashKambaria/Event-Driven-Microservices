package net.learningkafka.basedomain.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
	private String name;
	private String email;
	private int qty;
	private double totalPrice;
}
