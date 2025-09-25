package com.jsp.spring.ooa.controller;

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
import com.jsp.spring.ooa.service.FoodService;

@RestController
@RequestMapping("/food/api")
public class FoodController {

    @Autowired
	private FoodService foodService;
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Food>> createFood(@RequestBody Food food) {
		Food saved = foodService.createFood(food);
		
		ResponseStructure<Food> apiResponse = new ResponseStructure<>();
		apiResponse.setData(saved);
		apiResponse.setMessage("Food added successfully");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
	}
	
	//Getting food by Id
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Food>> getFoodById(@PathVariable Integer id) {
		Food response = foodService.getFoodById(id);
		
		ResponseStructure apiResponse = new ResponseStructure<>();
		apiResponse.setData(response);
		apiResponse.setMessage("Food Object Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<>(apiResponse, HttpStatus.OK);
	}
	
	//Fetching All Food
	@GetMapping("/all")
	public ResponseEntity<ResponseStructure<Page<Food>>> getAllFood(
			@RequestParam(defaultValue = "0", required = false) int pageNum,
			@RequestParam(defaultValue = "5", required = false) int pageSize) {
		
		Page<Food> page = foodService.getAllFood(pageNum, pageSize);
		
		ResponseStructure<Page<Food>> apiResponse = new ResponseStructure();
		apiResponse.setData(page);
		apiResponse.setMessage("All Food Fetched Successfully");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return ResponseEntity.ok(apiResponse);
	}
	
	//Updating Food
	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseStructure<Food>> updateFood(@PathVariable Integer id, @RequestBody Food updateFood) {
		Food updated = foodService.updateFood(id, updateFood);
		
		ResponseStructure<Food> apiResponse = new ResponseStructure<Food>();
		apiResponse.setData(updated);
		apiResponse.setMessage("Food Object Updated Successfully");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<>(apiResponse, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity deleteFood(@PathVariable Integer id) {
		
		foodService.deleteFood(id);
		
		return new ResponseEntity(HttpStatus.NO_CONTENT);
	}
}