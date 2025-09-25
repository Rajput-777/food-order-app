package com.jsp.spring.ooa.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.jsp.spring.ooa.dto.ResponseStructure;
import com.jsp.spring.ooa.entity.User;
import com.jsp.spring.ooa.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user/api")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<User>> createUser(@Valid @RequestBody User user) {
		User response = userService.createUser(user);
		
		ResponseStructure<User> apiResponse = new ResponseStructure<>();
		
		apiResponse.setData(response);
		apiResponse.setMessage("User is Created");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<ResponseStructure<User>>(apiResponse, HttpStatus.CREATED);	
	}
	
	@GetMapping("/getuser/{id}")
	public ResponseEntity<ResponseStructure<User>> getUser(@PathVariable Integer id) {
//		User user = userService.getUser(id);
//		return ResponseEntity.ok(user);
		
		User reponse = userService.getUser(id);
		ResponseStructure<User> apiResponse = new ResponseStructure();
		apiResponse.setData(reponse);
		apiResponse.setMessage("User is found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStructure<User>>(apiResponse, HttpStatus.OK);
	}
	
	@GetMapping("/Allusers")
	public ResponseEntity<ResponseStructure<List<User>>> getAllUsers() {
		List<User> response = userService.getAllUsers();
		
		ResponseStructure<List<User>> apiResponse = new ResponseStructure();
		apiResponse.setData(response);
		apiResponse.setMessage("All Users Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<>(apiResponse, HttpStatus.OK);
	}
	
	@PutMapping("/assignOrders/{userid}")
	public ResponseEntity<User> assignOrdersToUser(@PathVariable Integer userid, @RequestBody List<Integer> ordersIds) {
		User updatedUser = userService.assignOrdersTouser(userid, ordersIds);
		
		return ResponseEntity.ok(updatedUser);
	}
	
	@PutMapping("/updateUser/{id}")
	public ResponseEntity<ResponseStructure<User>> updateUser(@RequestBody User user, @PathVariable Integer id) {
		User updateUser = userService.updateUser(user, id);
		
		ResponseStructure<User> apiResponse = new ResponseStructure();
		apiResponse.setData(updateUser);
		apiResponse.setMessage("User updated");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<>(apiResponse, HttpStatus.OK);
	}
	
	@PatchMapping("/{id}/user/uploadImage")
	public ResponseEntity<ResponseStructure<String>> uploadImage(@RequestBody MultipartFile image, @PathVariable Integer id) throws IOException {
		String response = userService.uploadImage(image, id);
		
		ResponseStructure<String> apiResponse = new ResponseStructure();
		apiResponse.setData(response);
		apiResponse.setMessage("Success");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<>(apiResponse, HttpStatus.OK);
	}
	
	@GetMapping(value="/{id}/user/getImage", produces = {MediaType.IMAGE_JPEG_VALUE, MediaType.IMAGE_PNG_VALUE})
	public ResponseEntity<ResponseStructure<byte[]>> getImage(@PathVariable Integer id) {
		byte[] image = userService.getImage(id);
		
		ResponseStructure<byte[]> apiResponse = new ResponseStructure<>();
		apiResponse.setData(image);
		apiResponse.setMessage("Success");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG)
				.contentType(MediaType.IMAGE_PNG)
				.body(apiResponse);
	}
	
	@CacheEvict(value = "user_cache", allEntries = true)
	@Scheduled(fixedRate = 120000) //evict cache every 2 minutes
	public void evictAllCache() {
		System.out.println("Evicting all entries from 'user_cache' cache");
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteUse(@PathVariable Integer id) {
		userService.deleteUser(id);
		
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	@PatchMapping("/cancleOrder/{orderId}")
	public ResponseEntity<String> cancleOrderByUser(@PathVariable Integer orderId) {
		userService.cancleOrderByUser(orderId);
		
		return ResponseEntity.ok("Order cancled succesfully");
	}
}