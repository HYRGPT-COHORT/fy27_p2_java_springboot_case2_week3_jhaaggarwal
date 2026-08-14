package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.IssueView;
import com.deloitte.dto.LoginDto;
import com.deloitte.entity.User;
import com.deloitte.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Management", description = "APIs for managing users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	//GET /api/users - list all users
	@Operation(summary = "Get all users")
	@GetMapping
	public ResponseEntity<List<User>> getAllUsers(){
		return ResponseEntity.ok(userService.getAllUsers());
		
	}
	
	//POST /api/users - create a new user
	@Operation(summary = "Create a new user")
	@PostMapping
	public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
		User created = userService.createUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
		
	}
	
	//POST /api/users/Login - authenticate a user
	@Operation(summary = "Login")
	@PostMapping("/login")
	public ResponseEntity<User> login(@Valid @RequestBody LoginDto loginDto) {
		return ResponseEntity.ok(userService.login(loginDto));
	}
	
	//GET /api/users/{userId} - get a user by ID
	@Operation(summary = "Get a user by ID")
	@GetMapping("/{userId}")
	public ResponseEntity<User> getUserId(@PathVariable long userId) {
		return ResponseEntity.ok(userService.getUser(userId));
	}
	
	//GET /api/users/{userId}/issues - issues assigned to a user (calls issue-service)
    @Operation(summary = "Get issues assigned to a user")
    @GetMapping("/{userId}/issues")
    public ResponseEntity<List<IssueView>> getUserIssues(@PathVariable long userId) {
        return ResponseEntity.ok(userService.getIssuesByUser(userId));
    }
	

}
