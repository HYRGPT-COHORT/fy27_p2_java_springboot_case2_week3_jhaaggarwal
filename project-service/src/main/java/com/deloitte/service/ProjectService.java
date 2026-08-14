package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.IssueView;
import com.deloitte.entity.Project;

public interface ProjectService {
	
	Project createProject(Project project);
	
	Project getProject(long projectId);
	
	List<Project> getAllProjects();
	
	Project updateProject(long projectId, Project project);
	
	void deleteProject(long projectId);
	
	// projects owned by a given user
    List<Project> getProjectsByOwner(long ownerId);
    
    // Inter-service: issues that belong to a project (fetched from issue-service)
    List<IssueView> getIssuesByProject(long projectId);

}
