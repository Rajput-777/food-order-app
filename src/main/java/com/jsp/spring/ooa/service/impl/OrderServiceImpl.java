package com.jsp.spring.ooa.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.jsp.spring.ooa.dto.BillResponse;
import com.jsp.spring.ooa.dto.OrderItemRequest;
import com.jsp.spring.ooa.dto.OrderRequest;
import com.jsp.spring.ooa.dto.PaymentDto;
import com.jsp.spring.ooa.entity.Food;
import com.jsp.spring.ooa.entity.Order;
import com.jsp.spring.ooa.entity.OrderItem;
import com.jsp.spring.ooa.entity.OrderStatus;
import com.jsp.spring.ooa.entity.Restaurant;
import com.jsp.spring.ooa.entity.User;
import com.jsp.spring.ooa.exception.PaymentFailedException;
import com.jsp.spring.ooa.repository.OrderRepository;
import com.jsp.spring.ooa.repository.UserRepository;
import com.jsp.spring.ooa.service.FoodService;
import com.jsp.spring.ooa.service.OrderService;
import com.jsp.spring.ooa.service.RestaurantService;
import com.jsp.spring.ooa.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

	private final RestaurantService restaurantService;
	private final FoodService foodService;
	private final OrderRepository orderRepository;
	private final UserService userService;
	
	@Override
	public BillResponse generateBill(OrderRequest orderRequest) {
		//Needed so we can include the restaurant name in the bill.
		Restaurant restaurant = restaurantService.getById(orderRequest.getRestaurantId());
		StringBuilder summary = new StringBuilder();
		
		float totalPrice = 0;
		
		/*Loop through each ordered item
		 * Fetch food from DB using foodId.

	     * Calculate price → price per item * quantity.

		 * Add to total price.

		 * Append item details to summary (like a printed receipt).
		 */
		for (OrderItemRequest orderItem : orderRequest.getOrderItems()) {
			Food food = foodService.getFoodById(orderItem.getFoodId());
			float price = food.getPrice() * orderItem.getQuantity();
			totalPrice += price;
			summary.append(food.getName()).append("X").append(orderItem.getQuantity()).append(" = ").append(price).append(" \n");
		}
		return new BillResponse(restaurant.getName(), summary.toString(), totalPrice);
	}


	@Override
	public String payAndPlaceOrder(PaymentDto payment) {
		if (payment.isPaymentSuccessful()) {
			Order order = new Order();
			order.setStatus(OrderStatus.PLACED);
			
			Restaurant restaurant = restaurantService.getById(payment.getRestaurantId());
			//Set restaurant to order
			order.setRestaurant(restaurant);

			//set user to order
			User user = userService.getUser(payment.getUserid());
			order.setUser(user);
			
			List<OrderItem> items = new ArrayList();
			double totalPrice = 0;
			
			for (OrderItemRequest request : payment.getOrderItem()) {
				Food food =  foodService.getFoodById(request.getFoodId());
				
				OrderItem orderItem = new OrderItem();
				orderItem.setFood(food);
				orderItem.setQuantity(request.getQuantity());
				orderItem.setOrder(order);
				
				items.add(orderItem);
				
				double price = food.getPrice() * request.getQuantity();
				totalPrice += price;
			}
			
			order.setTotalPrice(totalPrice);
			order.setOrderItems(items);
			orderRepository.save(order);
			return "Order has been placed";
		} else {
			throw new PaymentFailedException("Payment was not successful, hence order cannot be placed");
		}
	}


	@Override
	public void deleteOrder(Integer orderId) {
		Order order = getOrder(orderId);
		orderRepository.delete(order);
	}


	@Override
	public Order getOrder(Integer id) {
		Optional<Order> order = orderRepository.findById(id);
		
		if (order.isPresent()) {
			return order.get();
		}
		throw new NoSuchElementException("Order with ID: " + id + " does not exits");
	}


	@Override
	public Order updateStatusByAdmin(OrderStatus status, Integer id) {
		Order order = getOrder(id);
		order.setStatus(status);
		return orderRepository.save(order);
	}


	@Override
	public String cancleOrder(Integer id) {
		Order order = getOrder(id);
		order.setStatus(OrderStatus.CANCELLED);
		orderRepository.save(order);
		return "Order cancelled, your money will be refunded in 2 business hours";
	}
}
