package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.IssueDetails;
import com.deloitte.entity.Issue;

public interface IssueService {
	
	Issue createIssue(Issue issue);
	
	Issue getIssue(long issueId);
	
	List<Issue> getAllIssues();
	
	Issue updateIssue(long issueId, Issue issue);
	
	void deleteIssue(long issueId);
	
	List<Issue> getIssuesByProject(long projectId);
	
	List<Issue> getIssuesByAssignee(long assigneeId);
	
	List<Issue> getIssuesByReporter(long reporterId);
	
	// Inter-service: issue + its project and users pulled from the other services
    IssueDetails getIssueDetails(long issueId);

}
