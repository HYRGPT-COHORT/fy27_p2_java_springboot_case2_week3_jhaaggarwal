package com.deloitte.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectView {
	
    private long projectId;
    private String name;
    private String description;
    private long ownerId;
}