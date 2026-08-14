package com.deloitte.dto;

import com.deloitte.entity.Issue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueDetails {
    private Issue issue;
    private ProjectView project;
    private UserView reporter;
    private UserView assignee;
}