package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueClient;
import com.deloitte.dto.IssueView;
import com.deloitte.entity.Project;
import com.deloitte.exception.ProjectNotFoundException;
import com.deloitte.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {
	
	@Autowired
	private ProjectRepository projectRepository;
	
	@Autowired
	private IssueClient issueClient;

	@Override
	public Project createProject(Project project) {
		
		return projectRepository.save(project);
	}

	@Override
	public Project getProject(long projectId) {
		
		return projectRepository.findById(projectId)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found with ID: " + projectId));
	}

	@Override
	public List<Project> getAllProjects() {
		
		return projectRepository.findAll();
	}

	@Override
	public Project updateProject(long projectId, Project project) {
		
		Project existing = getProject(projectId);
		existing.setName(project.getName());
		existing.setDescription(project.getDescription());
		existing.setOwnerId(project.getOwnerId());
		
		return projectRepository.save(existing);
	}

	@Override
	public void deleteProject(long projectId) {
		
		Project existing = getProject(projectId);
		projectRepository.delete(existing);
		
	}

	@Override
	public List<Project> getProjectsByOwner(long ownerId) {
		
		return projectRepository.findByOwnerId(ownerId);
	}

	@Override
	public List<IssueView> getIssuesByProject(long projectId) {
		 
		// make sure the project exists first (throws 404 if not)
        getProject(projectId);
        return issueClient.getIssuesByProject(projectId);
	}

}
