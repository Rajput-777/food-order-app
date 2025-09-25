package com.jsp.spring.ooa.controller;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.spring.ooa.dto.ResponseStructure;
import com.jsp.spring.ooa.entity.Food;
import com.jsp.spring.ooa.entity.Order;
import com.jsp.spring.ooa.entity.Restaurant;
import com.jsp.spring.ooa.service.RestaurantService;

@RestController
@RequestMapping("/restaurant/api")

/*
 * / Layer What it does RestaurantController -> Handles HTTP requests
 * RestaurantService -> Defines service methods (just the names)
 * RestaurantServiceImpl -> Implements those methods using the repository
 * RestaurantRepository -> Talks to the database using Spring Data JPA
 */
public class RestaurantController {

	@Autowired
	private RestaurantService restaurantService;

	// Saving Restaurants in Database
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Restaurant>> createRestaurant(@RequestBody Restaurant restaurant) {
		Restaurant saveObject = restaurantService.createRestaurant(restaurant);
		ResponseStructure apiResponse = new ResponseStructure<>();
		apiResponse.setData(restaurant);
		apiResponse.setMessage("Restaurant object created Successfully");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());

		return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
	}

	// Getting Restaurant by Id
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Restaurant>> getById(@PathVariable Integer id) {
		Restaurant response = restaurantService.getById(id);
		ResponseStructure apiResponse = new ResponseStructure<>();
		apiResponse.setData(response);
		apiResponse.setMessage("Restaurant Object Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(apiResponse, HttpStatus.OK);
	}

	// Fetching All Restaurant
	@GetMapping("/all")
	public ResponseEntity<ResponseStructure<Page>> getAllRestaurant(
			@RequestParam(defaultValue = "0", required = false) int pageNum,
			@RequestParam(defaultValue = "5", required = false) int pageSize,
			@RequestParam(defaultValue = "createdAt", required = false) String sortBy) {

		/*/
		 * Calls the service layer to get the paginated data.
		 * Returns a Page<Restaurant> object, like (list of restaurant,page number,total pages and pagination info
		 */
		Page response = restaurantService.getAllRestaurant(pageNum, pageSize, sortBy);

		ResponseStructure<Page> apiresponse = new ResponseStructure<>();
		apiresponse.setData(response);
		apiresponse.setMessage("All Restaurant Fetched Successfully");
		apiresponse.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(apiresponse, HttpStatus.OK);
//		return ResponseEntity.ok(apiresponse);
	}

	// Updating Restaurant
	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseStructure<Restaurant>> updateRestaurant(@PathVariable Integer id,
			@RequestBody Restaurant updateRestaurant) {
		Restaurant updated = restaurantService.updateRestaurant(id, updateRestaurant);

		ResponseStructure<Restaurant> apiresponse = new ResponseStructure<>();
		apiresponse.setData(updated);
		apiresponse.setMessage("Restaurant Object Updated Successfully");
		apiresponse.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(apiresponse, HttpStatus.OK);
	}

	// A 204 response must not include a message body.
	// Deleting Restaurant Details from DB
	@DeleteMapping("/delete/{id}")
	public ResponseEntity deleteRestaurant(@PathVariable Integer id) {
		restaurantService.deleteRestaurant(id);

		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	/*
	 * Set<Integer> food: expects a list of food IDs in the request body (like [1, 2, 3]).
	 */
	@PostMapping("/{restaurantId}/assignFood")
	public ResponseEntity<ResponseStructure<Restaurant>> assignFood(@PathVariable Integer 
			restaurantId, @RequestBody Set<Integer> food) {
		
		//Calls the service method to assign the food items to the restaurant.
		Restaurant restaurant = restaurantService.assignFood(restaurantId, food);
		
		ResponseStructure<Restaurant> apiResponse = new ResponseStructure<>();
		apiResponse.setData(restaurant);
		apiResponse.setMessage("Assigned");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return ResponseEntity.ok(apiResponse);
	}
	
	//To get All assigned Food to particular restaurant By restaurantId
	@GetMapping("/all/{id}")
	public ResponseEntity<ResponseStructure<List<Food>>> getFoodByRestaurantId(@PathVariable Integer id) {
		List<Food> foods = restaurantService.findFoodByRestaurantId(id);
		
		ResponseStructure<List<Food>> apiResponse = new ResponseStructure<>();
		apiResponse.setData(foods);
		apiResponse.setMessage("Food Items Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return ResponseEntity.ok(apiResponse);
	}
	
	//To fetch all Orders by restaurantId
	@GetMapping("/getAllOrders/{id}")
	public ResponseEntity<ResponseStructure<List<Order>>> getOrdersByRestaurant(@PathVariable Integer id) {
		ResponseStructure<List<Order>> apiResponse = new ResponseStructure();
		apiResponse.setData(restaurantService.findOrderByRestaurantId(id));
		apiResponse.setMessage("Orders Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return ResponseEntity.ok(apiResponse);
	}
}