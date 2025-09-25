package com.jsp.spring.ooa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.spring.ooa.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer>{
	
}