package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.IssueView;
import com.deloitte.entity.Project;
import com.deloitte.service.ProjectService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects")
@Tag(name = "Project Management", description = "APIs for managing projects")
public class ProjectController {
	
	@Autowired
	private ProjectService projectService;
	
	//GET /api/projects- List all projects
	@Operation(summary = "Get all Projects")
	@GetMapping
	public ResponseEntity<List<Project>> getAllProjects() {
		
		return ResponseEntity.ok(projectService.getAllProjects());
	}
	
	// POST /api/projects- Create a project
	@Operation(summary = "Create a new Project")
	@PostMapping
	public ResponseEntity<Project> createProject(@Valid @RequestBody Project project) {
		
		Project created = projectService.createProject(project);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}
	
	// GET /api/projects/{projectId} — get a project by id
	@Operation(summary = "Get a Project by ID")
	@GetMapping("/{projectId}")
	public ResponseEntity<Project> getProject(@PathVariable long projectId) {
		
		return ResponseEntity.ok(projectService.getProject(projectId));
	}
	
	// PUT /api/projects/{projectId} — update a project
	@Operation(summary = "Update the Project")
	@PutMapping("/{projectId}")
	public ResponseEntity<Project> updateProject(@PathVariable long projectId, @Valid @RequestBody Project project) {
		
		return ResponseEntity.ok(projectService.updateProject(projectId, project));
	}
	
	 // DELETE /api/projects/{projectId} — delete a project
	@Operation(summary = "Delete the Project")
	@DeleteMapping("/{projectId}")
	public ResponseEntity<Void> deleteProject(@PathVariable long projectId) {
		
		projectService.deleteProject(projectId);
		return ResponseEntity.noContent().build();
	}
	
	 // GET /api/projects/owner/{ownerId} — projects owned by a user
    @Operation(summary = "Get Projects by Owner")
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Project>> getProjectsByOwner(@PathVariable long ownerId) {
        
        return ResponseEntity.ok(projectService.getProjectsByOwner(ownerId));
    }
    
    // GET /api/projects/{projectId}/issues — issues in a project (calls issue-service)
    @Operation(summary = "Get Issues in a Project")
    @GetMapping("/{projectId}/issues")
    public ResponseEntity<List<IssueView>> getProjectIssues(@PathVariable long projectId) {
        
        return ResponseEntity.ok(projectService.getIssuesByProject(projectId));
    }
	
	

}
