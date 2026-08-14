package com.deloitte.client;

import com.deloitte.dto.UserView;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "USER-SERVICE")
public interface UserClient {
	
    @GetMapping("/api/users/{userId}")
    UserView getUser(@PathVariable("userId") long userId);
    
}