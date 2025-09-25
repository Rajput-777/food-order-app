package com.jsp.spring.ooa.service.impl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.jsp.spring.ooa.entity.Food;
import com.jsp.spring.ooa.entity.Restaurant;
import com.jsp.spring.ooa.repository.FoodRepository;
import com.jsp.spring.ooa.repository.RestaurantRepository;
import com.jsp.spring.ooa.service.FoodService;

@Service
public class FoodServiceImpl implements FoodService{

    private final RestaurantRepository restaurantRepository;
	
	@Autowired
	private FoodRepository foodRepository;

    FoodServiceImpl(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

	@Override
	public Food createFood(Food food) {
		
		return foodRepository.save(food);
	}

	@Override
	public Food getFoodById(Integer id) {
		
		Optional<Food> response = foodRepository.findById(id);
		
		if (response.isPresent()) {
			return response.get();
		} else {
			throw new NoSuchElementException("Restaurant with ID:" + id +" not found" );
		}
	}

	@Override
	public Page<Food> getAllFood(int pageNum, int pageSize) {
		Pageable pageable = PageRequest.of(pageNum, pageSize);
		Page page = foodRepository.findAll(pageable);
		return page;
	}

	@Override
	public Food updateFood(Integer id, Food updateFood) {
		Food existing = getFoodById(id);
		existing.setName(updateFood.getName());
		existing.setDescription(updateFood.getDescription());
		existing.setPrice(updateFood.getPrice());
	
		return foodRepository.save(existing);
	}

	/*/
	 1. Data Integrity:

     * If a food is linked to restaurants, you must remove the association before deleting it.

	 * Otherwise, the foreign key in the join table might cause a constraint violation.

     2. Avoid Orphaned Records:

     * Removing the food from each restaurant ensures there are no dangling references.
	 */
	@Override
	public void deleteFood(Integer id) {
		Food food = getFoodById(id);
		/*
		 * This gets a list of Restaurant objects that are associated with this food.
		 * There is a Many-to-Many relationship between Restaurant and Food, 
		 * which is stored in a join table
		 */
		List<Restaurant> restaurants = food.getRestaurants();
		
		//If the food item is not associated with any restaurant, it’s safe to delete directly.
		if (restaurants.size() == 0) {
			foodRepository.delete(food);
			return;
		}
		
		/*
		 * If the food is associated with one or more restaurants:

         * Iterate through each restaurant.

         * From each restaurant’s food list, remove this particular Food item.

         * This removes the association from the owning side of the relationship.
		 */
		for (Restaurant restaurant : restaurants) {
			restaurant.getFood().remove(food);
		}
		
		restaurantRepository.saveAll(restaurants);
		foodRepository.delete(food);
	}	
}