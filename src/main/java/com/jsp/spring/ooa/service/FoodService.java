package com.jsp.spring.ooa.service;

import org.springframework.data.domain.Page;

import com.jsp.spring.ooa.entity.Food;

public interface FoodService {
	
	Food createFood(Food food);
	
	Food getFoodById(Integer id);
	
	Page<Food> getAllFood(int pageNum, int pageSize);
	
	Food updateFood(Integer id, Food updateFood);
	
	void deleteFood(Integer id);
}