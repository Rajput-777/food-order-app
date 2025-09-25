package com.jsp.spring.ooa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jsp.spring.ooa.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	
}
