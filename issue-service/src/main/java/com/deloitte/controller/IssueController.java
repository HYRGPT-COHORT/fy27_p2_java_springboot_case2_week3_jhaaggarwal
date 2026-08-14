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

import com.deloitte.dto.IssueDetails;
import com.deloitte.entity.Issue;
import com.deloitte.service.IssueService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/issues")
@Tag(name = "Issue Management", description = "APIs for managing issues")
public class IssueController {
	
	@Autowired
	private IssueService issueService;
	
	// GET /api/issues — list all issues
	@Operation(summary = "Get all Issues")
	@GetMapping
	public ResponseEntity<List<Issue>> getAllIssues() {
		
		return ResponseEntity.ok(issueService.getAllIssues());
	}
	
	// POST /api/issues — create an issue
	@Operation(summary = "Create a new Issue")
    @PostMapping
    public ResponseEntity<Issue> createIssue(@Valid @RequestBody Issue issue) {
        Issue created = issueService.createIssue(issue);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // GET /api/issues/{issueId} — get an issue by id
	@Operation(summary = "Get an Issue by ID")
	@GetMapping("/{issueId}")
    public ResponseEntity<Issue> getIssue(@PathVariable long issueId) {
        return ResponseEntity.ok(issueService.getIssue(issueId));
    }

    // PUT /api/issues/{issueId} — update an issue
	@Operation(summary = "Update an Issue")
	@PutMapping("/{issueId}")
    public ResponseEntity<Issue> updateIssue(@PathVariable long issueId,
                                             @Valid @RequestBody Issue issue) {
        return ResponseEntity.ok(issueService.updateIssue(issueId, issue));
    }

    // DELETE /api/issues/{issueId} — delete an issue
	@Operation(summary = "Delete the Issue")
	@DeleteMapping("/{issueId}")
    public ResponseEntity<Void> deleteIssue(@PathVariable long issueId) {
        issueService.deleteIssue(issueId);
        return ResponseEntity.noContent().build();
    }

    // GET /api/issues/project/{projectId} — issues in a project
	@Operation(summary = "Issues in a Project")
	@GetMapping("/project/{projectId}")
    public ResponseEntity<List<Issue>> getIssuesByProject(@PathVariable long projectId) {
        return ResponseEntity.ok(issueService.getIssuesByProject(projectId));
    }

    // GET /api/issues/assignee/{assigneeId} — issues assigned to a user
	@Operation(summary = "Issues assigned to a user")
	@GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<Issue>> getIssuesByAssignee(@PathVariable long assigneeId) {
        return ResponseEntity.ok(issueService.getIssuesByAssignee(assigneeId));
    }

    // GET /api/issues/reporter/{reporterId} — issues raised by a user
	@Operation(summary = "Issues raised by a User")
	@GetMapping("/reporter/{reporterId}")
    public ResponseEntity<List<Issue>> getIssuesByReporter(@PathVariable long reporterId) {
        return ResponseEntity.ok(issueService.getIssuesByReporter(reporterId));
    }
	
	// GET /api/issues/{issueId}/details — issue with its project + users (inter-service)
    @Operation(summary = "Get full Issue details with project and users")
    @GetMapping("/{issueId}/details")
    public ResponseEntity<IssueDetails> getIssueDetails(@PathVariable long issueId) {
        return ResponseEntity.ok(issueService.getIssueDetails(issueId));
    }



}
