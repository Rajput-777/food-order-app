package com.jsp.spring.ooa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.spring.ooa.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer>{
	
}