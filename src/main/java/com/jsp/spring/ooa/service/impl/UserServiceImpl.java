package com.jsp.spring.ooa.service.impl;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.jsp.spring.ooa.entity.Order;
import com.jsp.spring.ooa.entity.OrderStatus;
import com.jsp.spring.ooa.entity.User;
import com.jsp.spring.ooa.repository.OrderRepository;
import com.jsp.spring.ooa.repository.UserRepository;
import com.jsp.spring.ooa.service.UserService;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Override
	public User createUser(User user) {
		return userRepository.save(user);
	}
	
	@Override
	public User getUser(Integer id) {
		return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with ID: " +id+ " not found"));
	}
	
	@Cacheable(value = "user_cache")
	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}
	
	@CachePut(value = "user_cache", key = "#id")
	@Override
	public User updateUser(User user, Integer id) {
		User existingUser = getUser(id);
		
		existingUser.setName(user.getName());
		existingUser.setEmail(user.getEmail());
		existingUser.setPassword(user.getPassword());
		existingUser.setContactNumber(user.getContactNumber());
		existingUser.setAddress(user.getAddress());
		existingUser.setGender(user.getGender());
		
		return userRepository.save(existingUser); //save updated user
	}
	
	@Override
	public User assignOrdersTouser(Integer userid, List<Integer> ordersIds) {
		User user = userRepository.findById(userid).orElseThrow(() -> new RuntimeException("User not found"));
		
		List<Order> orders = orderRepository.findAllById(ordersIds);
		if (orders.isEmpty()) {
			throw new RuntimeException("No orders found for given ID's");
		}
		
		//Assign orders to users
		for (Order order : orders) {
			order.setUser(user);
		}
		
		orderRepository.saveAll(orders);
		return userRepository.findById(userid).get();
	}
	
	@Override
	public String uploadImage(MultipartFile file, Integer id) throws IOException {
		byte[] image =  file.getBytes();
		User user = getUser(id);
		user.setImage(image);
		userRepository.save(user);
		return "Image uploaded";
	}

	@Override
	public byte[] getImage(Integer id) {
		User user = getUser(id);
		byte[] image = user.getImage();
		if (image == null || image.length == 0) {
			throw new NoSuchElementException("User with ID: " +id+ " does not have any image");
		}
		return image;
	}

	@CacheEvict(value = "user_cache", key = "#id")
	@Override
	public void deleteUser(Integer id) {
		User existingUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with ID: " + id + " not found"));
		
		userRepository.delete(existingUser);
	}

	@Override
	public void cancleOrderByUser(Integer orderId) {
		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new RuntimeException("Order not found with ID "+orderId));
		
		order.setStatus(OrderStatus.CANCELLED);
		orderRepository.save(order);
		
	}
}