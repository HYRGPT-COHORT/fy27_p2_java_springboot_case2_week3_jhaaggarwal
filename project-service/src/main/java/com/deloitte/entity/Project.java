package com.deloitte.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "projects")
public class Project {
	
	@Id
	@TableGenerator(name = "project_gen", table = "project_id_gen",
				pkColumnName = "gen_name", valueColumnName = "gen_val",
				pkColumnValue = "project_id", initialValue = 2002, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "project_gen")
	private long projectId;
	
	@NotBlank(message = "Project name is required")
	private String name;
	
	@Lob
	private String description;
	
	// Cross-service FK to users.user_id
	@Positive(message = "Owner id is required")
    private long ownerId;

}
