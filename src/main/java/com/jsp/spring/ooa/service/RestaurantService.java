package com.jsp.spring.ooa.service;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;

import com.jsp.spring.ooa.entity.Food;
import com.jsp.spring.ooa.entity.Order;
import com.jsp.spring.ooa.entity.Restaurant;

public interface RestaurantService {

	Restaurant createRestaurant(Restaurant restaurant);

	Restaurant getById(Integer id);

	Page getAllRestaurant(int pageNum, int pageSize, String sortBy);

	Restaurant updateRestaurant(Integer id, Restaurant updatedRestaurant);

	void deleteRestaurant(Integer id);
	
	Restaurant assignFood(Integer restaurantId, Set<Integer> foodId);
	
	List<Food> findFoodByRestaurantId(Integer id); 
	
	List<Order> findOrderByRestaurantId(Integer id);
	
}