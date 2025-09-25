package com.jsp.spring.ooa.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.jsp.spring.ooa.entity.User;

public interface UserService {
	User createUser(User user);
	
	User getUser(Integer id);
	
	List<User> getAllUsers();
	
	User updateUser(User user, Integer id);
	
	User assignOrdersTouser(Integer userid, List<Integer> ordersIds);
	
	void deleteUser(Integer id);
	
	void cancleOrderByUser(Integer orderId);
	
	String uploadImage(MultipartFile file, Integer id) throws IOException;
	
	byte[] getImage(Integer id);	
	
}
