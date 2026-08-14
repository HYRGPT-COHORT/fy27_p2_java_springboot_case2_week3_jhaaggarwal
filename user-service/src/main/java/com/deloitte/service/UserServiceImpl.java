package com.deloitte.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueClient;
import com.deloitte.dto.IssueView;
import com.deloitte.dto.LoginDto;
import com.deloitte.entity.User;
import com.deloitte.exception.UserNotFoundException;
import com.deloitte.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j   // generates the log field
@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private IssueClient issueClient;
	
	@Autowired
    private PasswordEncoder passwordEncoder;

	@Override
	public User createUser(User user) {
		
		// never store the raw password - hash it first
        user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user);
	}

	@Override
	public User login(LoginDto loginDto) {

		log.info("Login attempt: email=[{}]", loginDto.getEmail()); // never log the password
		
		User user = userRepository.findByEmail(loginDto.getEmail());
        
        if(user == null || !passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new UserNotFoundException("Invalid Email or Password");
        }
        
        return user;
	}

	@Override
	public User getUser(long userId) {
		
		return userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));
	}

	@Override
	public List<User> getAllUsers() {
		
		return userRepository.findAll();
	}

	@Override
	public List<IssueView> getIssuesByUser(long userId) {
		
		// make sure the user exists first (throws 404 if not)
        getUser(userId);
        return issueClient.getIssuesByAssignee(userId);
	}
	

}
