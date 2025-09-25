package com.jsp.spring.ooa.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemRequest {
	@NotNull
	private Integer foodId; //identifies which food from the restaurant menu.
	@Min(1)
	private int quantity; //how many units of that food.
}