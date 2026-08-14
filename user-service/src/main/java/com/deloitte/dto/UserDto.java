package com.deloitte.dto;

import com.deloitte.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
	
	private long userId;
	
	private String email;
	
	private String name;
	
	private String password;
	
	private Role role;

}
