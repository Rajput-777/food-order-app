package com.jsp.spring.ooa.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
//It automatically generates getters, setters, toString()
@Data
public class OrderItem {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	//It means how many items of that food are ordered.
	private int quantity;
	
	//Many OrderItems can be linked to one Food.
    //Example: OrderItems can reference Food(id = 5).
	@ManyToOne
	private Food food;
	
	//Many OrderItems can belong to one Order.
    //This lets you group multiple items into a single order.
	@JsonIgnore
	@ManyToOne
	private Order order;
}