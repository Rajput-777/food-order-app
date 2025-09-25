package com.jsp.spring.ooa.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "orders")
public class Order {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	//One Order can have many OrderItems.
	//mappedBy = "order" tells HIBERNATE that the foreign key is on the OrderItem side, specifically the field
	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
	List<OrderItem> orderItems;
	
	@JsonIgnore
	@ManyToOne
	private Restaurant restaurant;
	
	@JsonIgnore
	@ManyToOne
	private User user;
	
	@Enumerated(EnumType.STRING)
	private OrderStatus status;
	
	private Double totalPrice;
}

/*
 * Every order must belong to a user (no null user_id).
 * Fetching orders won’t always pull the whole User object unless you need it.
 * Removing order items from an order automatically removes them from the DB.
 */

//When you save an Order and set its user, Hibernate will automatically store the user_id in the orders table.