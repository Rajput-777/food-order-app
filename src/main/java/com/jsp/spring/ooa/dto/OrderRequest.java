package com.jsp.spring.ooa.dto;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequest {
	@NotNull
	private List<OrderItemRequest> orderItems; //all the items the customer wants
	@NotNull(message ="restaurant ID cannot be null")
	private Integer restaurantId; //tells which restaurant the order belongs to.
}