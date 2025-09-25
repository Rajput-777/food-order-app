package com.jsp.spring.ooa.entity;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Restaurant {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String name;
	private String address;
	private long contactNumber;
	private String email;
	@CreationTimestamp
	private LocalDate createdAt;
	@UpdateTimestamp
	private LocalDate updateAt;

	@ManyToMany
	/*"Each restaurant can have many food items, and the info should be stored in a join table
	 * named restaurant_food."
	 */ 
	@JoinTable(name = "restaurant_food", joinColumns = @JoinColumn(name = "id_restaurant"), 
	inverseJoinColumns = @JoinColumn(name = "id_food"))
	private List<Food> food;
	
	@OneToMany(mappedBy = "restaurant")
//	@JsonIgnore
	private List<Order> orders;
}


/*
 * Restaurant r1 = new Restaurant();
   r1.setName("Dominos");

   Food f1 = new Food();
   f1.setName("Pizza");

   Food f2 = new Food();
   f2.setName("Pasta");

   r1.setFood(List.of(f1, f2));
   restaurantRepository.save(r1);
 */
