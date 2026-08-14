package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.IssueView;
import com.deloitte.dto.LoginDto;
import com.deloitte.entity.User;

public interface UserService {
	
	User createUser(User user);
	
	User login(LoginDto loginDto );
	
	User getUser(long userId);
	
	List<User> getAllUsers();
	
	 // Inter-service: issues assigned to a user (fetched from issue-service)
    List<IssueView> getIssuesByUser(long userId);
	

}
