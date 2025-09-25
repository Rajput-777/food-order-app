package com.jsp.spring.ooa.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
//Generates a constructor with all three fields as parameters, so you can quickly create a BillResponse without setters.
@AllArgsConstructor
//BillResponse is used when your system needs to send the final bill details back to the client 
public class BillResponse {
	private String restaurantName;
	private String orderSummary; //(e.g., "2x Burger, 1x Fries").
	private double totalPrice;
}