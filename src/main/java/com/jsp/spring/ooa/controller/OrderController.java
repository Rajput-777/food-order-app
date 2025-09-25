package com.jsp.spring.ooa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.jsp.spring.ooa.dto.BillResponse;
import com.jsp.spring.ooa.dto.OrderRequest;
import com.jsp.spring.ooa.dto.PaymentDto;
import com.jsp.spring.ooa.dto.ResponseStructure;
import com.jsp.spring.ooa.entity.Order;
import com.jsp.spring.ooa.entity.OrderStatus;
import com.jsp.spring.ooa.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	
	@Autowired
	private OrderService orderService;
	
	@PostMapping("/generate-bill")
	public ResponseEntity<ResponseStructure<BillResponse>> generateBill(@RequestBody OrderRequest orderRequest) {
		BillResponse response = orderService.generateBill(orderRequest);
		
		ResponseStructure<BillResponse> apiResponse = new ResponseStructure<>();
		apiResponse.setData(response);
		apiResponse.setMessage("Bill has been generated");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
	}
	
	@PostMapping("/pay-and-place-order")
	public ResponseEntity<ResponseStructure<String>> payAndPlacedOrder(@RequestBody PaymentDto payment) {
		String data = orderService.payAndPlaceOrder(payment);
		
		ResponseStructure<String> apiResponse = new ResponseStructure<>();
		apiResponse.setData(data);
		apiResponse.setMessage("Order Placed");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Order>> getOrder(@PathVariable Integer id) {
		Order order = orderService.getOrder(id);
		
		ResponseStructure<Order> apiResponse = new ResponseStructure();
		apiResponse.setData(order);
		apiResponse.setMessage("Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return ResponseEntity.ok(apiResponse);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity deleteOrder(@PathVariable Integer id) {
		orderService.deleteOrder(id);
		return new ResponseEntity(HttpStatus.NO_CONTENT);
	}
	
	@PatchMapping("/updateStatus/{id}")
	public ResponseEntity<ResponseStructure<Order>> updateStatus(@PathVariable Integer id, @RequestParam OrderStatus status) {
		Order order = orderService.updateStatusByAdmin(status, id);
		ResponseStructure<Order> apiResponse = new ResponseStructure();
		
		apiResponse.setData(order);
		apiResponse.setMessage("Status Updated");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<>(apiResponse, HttpStatus.OK);
	}
	
	@PatchMapping("/cancleOrder/{id}")
	public ResponseEntity<ResponseStructure<String>> cancleOrder(@PathVariable Integer id) {
		String response = orderService.cancleOrder(id);
		
		ResponseStructure<String> apiResponse = new ResponseStructure();
		
		apiResponse.setData(response);
		apiResponse.setMessage("Order Cancled");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return ResponseEntity.ok(apiResponse);
	}
}