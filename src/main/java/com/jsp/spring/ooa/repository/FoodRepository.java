package com.jsp.spring.ooa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.spring.ooa.entity.Food;

public interface FoodRepository extends JpaRepository<Food, Integer>{
	
}
