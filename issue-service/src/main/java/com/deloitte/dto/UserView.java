package com.deloitte.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserView {
	
	private long userId;
	private String email;
	private String name;
	private String profile;
	private String role; // string is safe regardless of enum encoding on the wire

}
