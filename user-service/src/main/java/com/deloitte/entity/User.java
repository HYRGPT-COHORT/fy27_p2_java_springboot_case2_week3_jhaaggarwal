package com.deloitte.entity;

import com.deloitte.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")

public class User {
	
	@Id
	@TableGenerator(name = "user_gen", table = "user_id_gen", 
					pkColumnName = "gen_name", valueColumnName = "gen_val",
					pkColumnValue = "user_id", initialValue = 201, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "user_gen")
	private long userId;
	
	@Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    @Column(unique = true)
	private String email;
	
	@NotBlank(message = "Name is required")
	private String name;
	
	@NotBlank(message = "Password is required")
	private String password;
	
	@Lob //for storing Large Objects
	private String profile;
	
	@NotNull(message = "Role is required")
	@Enumerated(EnumType.ORDINAL)
	private Role role;
	

}
