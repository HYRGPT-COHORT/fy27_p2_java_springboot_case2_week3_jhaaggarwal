package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.client.ProjectClient;
import com.deloitte.client.UserClient;
import com.deloitte.dto.IssueDetails;
import com.deloitte.dto.ProjectView;
import com.deloitte.dto.UserView;
import com.deloitte.entity.Issue;
import com.deloitte.exception.IssueNotFoundException;
import com.deloitte.repository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService {
	
	@Autowired
	private IssueRepository issueRepository;
	
	@Autowired
    private ProjectClient projectClient;
    
    @Autowired
    private UserClient userClient;

	@Override
	public Issue createIssue(Issue issue) {

		return issueRepository.save(issue);
	}

	@Override
	public Issue getIssue(long issueId) {

		return issueRepository.findById(issueId)
				.orElseThrow(() -> new IssueNotFoundException("Issue not found with ID: " + issueId));
	}

	@Override
	public List<Issue> getAllIssues() {
	
		return issueRepository.findAll();
	}

	@Override
	public Issue updateIssue(long issueId, Issue issue) {
		
		Issue existing = getIssue(issueId);
		existing.setTitle(issue.getTitle());
		existing.setDescription(issue.getDescription());
		existing.setPriority(issue.getPriority());
		existing.setStatus(issue.getStatus());
		existing.setType(issue.getType());
		existing.setProjectId(issue.getProjectId());
		existing.setAssigneeId(issue.getAssigneeId());
		existing.setReporterId(issue.getReporterId());		
		return issueRepository.save(existing);
	}

	@Override
	public void deleteIssue(long issueId) {
		
		Issue existing = getIssue(issueId);
		issueRepository.delete(existing);
		
	}

	@Override
	public List<Issue> getIssuesByProject(long projectId) {
	
		return issueRepository.findByProjectId(projectId);
	}

	@Override
	public List<Issue> getIssuesByAssignee(long assigneeId) {

		return issueRepository.findByAssigneeId(assigneeId);
	}

	@Override
	public List<Issue> getIssuesByReporter(long reporterId) {

		return issueRepository.findByReporterId(reporterId);
	}

	@Override
	public IssueDetails getIssueDetails(long issueId) {
		
		 Issue issue = getIssue(issueId); //load the issue 
		 
		 // pull the related project and users from the other services
	     ProjectView project = projectClient.getProject(issue.getProjectId());
	     UserView reporter = userClient.getUser(issue.getReporterId());
	     UserView assignee = userClient.getUser(issue.getAssigneeId());
	     
	     return new IssueDetails(issue, project, reporter, assignee);
	}

}
