package com.deloitte.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deloitte.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
	// login now loads the user by email and checks the hashed password in the service
	User findByEmail(String email);
	
	
}
