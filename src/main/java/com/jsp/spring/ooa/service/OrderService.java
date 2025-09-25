package com.jsp.spring.ooa.service;

import com.jsp.spring.ooa.dto.BillResponse;
import com.jsp.spring.ooa.dto.OrderRequest;
import com.jsp.spring.ooa.dto.PaymentDto;
import com.jsp.spring.ooa.entity.Order;
import com.jsp.spring.ooa.entity.OrderStatus;

public interface OrderService {

	BillResponse generateBill(OrderRequest orderRequest);
	
	String payAndPlaceOrder(PaymentDto payment);
	
	void deleteOrder(Integer orderId);
	
	Order getOrder(Integer id);
	
	Order updateStatusByAdmin(OrderStatus status, Integer id);
	
	String cancleOrder(Integer id);
}
