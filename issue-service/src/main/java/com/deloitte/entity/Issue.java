package com.deloitte.entity;

import com.deloitte.enums.Priority;
import com.deloitte.enums.Status;
import com.deloitte.enums.Type;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "issues")
public class Issue {
	
	@Id
	@TableGenerator(name = "issue_gen", table = "issue_id_gen",
            pkColumnName = "gen_name", valueColumnName = "gen_val",
            pkColumnValue = "issue_id", initialValue = 102, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "issue_gen")
	private long issueId;
	
	@NotBlank(message = "Title is required")
	private String title;
	
	@Lob
	private String description;
	
	@Enumerated(EnumType.STRING)
	private Priority priority;
	
	@Enumerated(EnumType.STRING)
	private Status status;
	
	@Enumerated(EnumType.STRING)
	private Type type;
	
	
	// Cross-service FKs 
    private long projectId;    // -> projects.project_id
    private long reporterId;   // -> users.user_id (who raised it)
    private long assigneeId;   // -> users.user_id (who it's assigned to)
	
	

}
