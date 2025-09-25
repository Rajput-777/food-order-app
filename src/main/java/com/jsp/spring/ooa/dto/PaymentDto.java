package com.jsp.spring.ooa.dto;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentDto {
	//Similar to OrderRequest, but only includes the items being paid for.
	//Uses the same small DTO (OrderItemRequest) with foodId + quantity.
	@NotNull
	private List<OrderItemRequest> orderItem;
	private boolean isPaymentSuccessful;
	private Integer restaurantId;
	private Integer userid;
}
