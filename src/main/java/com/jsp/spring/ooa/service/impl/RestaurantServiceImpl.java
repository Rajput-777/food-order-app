package com.jsp.spring.ooa.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.jsp.spring.ooa.entity.Food;
import com.jsp.spring.ooa.entity.Order;
import com.jsp.spring.ooa.entity.Restaurant;
import com.jsp.spring.ooa.repository.FoodRepository;
import com.jsp.spring.ooa.repository.RestaurantRepository;
import com.jsp.spring.ooa.service.RestaurantService;

@Service
public class RestaurantServiceImpl implements RestaurantService {
	@Autowired
	private RestaurantRepository restaurantRepository;

	@Autowired
	private FoodRepository foodRepository;

	// Saving Restaurants in Database
	@Override
	public Restaurant createRestaurant(Restaurant restaurant) {

		return restaurantRepository.save(restaurant);
	}

	// Getting Restaurant by Id
	@Override
	public Restaurant getById(Integer id) {

//	  Optional<Restaurant>	response = restaurantRepository.findById(id);
//		
//	  	if (response.isPresent()) {
//	  		return response.get();
//	  	
//	  	} else {
//	  		
//	  		throw new NoSuchElementException("Restaurant with ID:" + id + "not found");
//	  	}

		return restaurantRepository.findById(id)
				.orElseThrow(() -> new NoSuchElementException("Restaurant with ID:" + id + " not found"));
	}

	// Fetching All Restaurant
	@Override
	public Page getAllRestaurant(int pageNum, int pageSize, String sortBy) {
		Sort sort = Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(pageNum, pageSize, sort);
		Page page = restaurantRepository.findAll(pageable);
		return page;
	}

	// Updating Restaurant
	@Override
	public Restaurant updateRestaurant(Integer id, Restaurant updatedRestaurant) {
		Restaurant existing = getById(id);
		existing.setAddress(updatedRestaurant.getAddress());
		existing.setContactNumber(updatedRestaurant.getContactNumber());
		existing.setEmail(updatedRestaurant.getEmail());
		existing.setName(updatedRestaurant.getName());

		return restaurantRepository.save(existing);
	}

	// Deleting Restaurant Details from DB
	@Override
	public void deleteRestaurant(Integer id) {
		Restaurant restaurant = getById(id);
		restaurantRepository.delete(restaurant);
	}

	// Assigning food items to Restaurant
	@Override
	public Restaurant assignFood(Integer restaurantId, Set<Integer> foodId) {
		Restaurant restaurant = getById(restaurantId);

		// Create a new empty list to hold the Food objects that will be assigned to the
		// restaurant.
		List<Food> foodItems = new ArrayList();

		/*
		 * / Finds the food item from the database using the foodRepository. If not
		 * found, throws an error like:
		 */
		for (Integer id : foodId) {
			Food food = foodRepository.findById(id)
					.orElseThrow(() -> new NoSuchElementException("Food with ID:" + id + " not found"));
			foodItems.add(food);
		}

		restaurant.setFood(foodItems);

		// Save the updated restaurant object back to the database.
		// This updates the join table (restaurant_food) as well.
		return restaurantRepository.save(restaurant);
	}

	@Override
	public List<Food> findFoodByRestaurantId(Integer id) {
		List<Food> food = restaurantRepository.findFoodByRestaurantId(id);
		if (food == null || food.size() == 0) {
			throw new NoSuchElementException(
					"Restaurant with id :" + id + " not found or the food is not assigned to restaurant");
		} else {
			return food;
		}
	}

	@Override
	public List<Order> findOrderByRestaurantId(Integer id) {
		List<Order> orders = restaurantRepository.findOrderByRestaurantId(id);
		
		if (orders == null || orders.size() == 0) {
			throw new NoSuchElementException("Restaurant with ID: " + id + " not found");
		} else {
		return orders;
		}
	}
}