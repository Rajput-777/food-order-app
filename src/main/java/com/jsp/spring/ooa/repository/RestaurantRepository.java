package com.jsp.spring.ooa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jsp.spring.ooa.entity.Food;
import com.jsp.spring.ooa.entity.Order;
import com.jsp.spring.ooa.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer>{
	@Query("SELECT r.food FROM Restaurant r WHERE r.id = :restaurantId")
	List<Food> findFoodByRestaurantId(@Param("restaurantId") Integer id);
	
	@Query("SELECT r.orders FROM Restaurant r WHERE r.id = :restaurantId")
	List<Order> findOrderByRestaurantId(@Param(value= "restaurantId") int id);
}