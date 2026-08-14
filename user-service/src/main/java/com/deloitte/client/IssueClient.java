package com.deloitte.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.dto.IssueView;

@FeignClient(name = "ISSUE-SERVICE")
public interface IssueClient {

    @GetMapping("/api/issues/assignee/{assigneeId}")
    List<IssueView> getIssuesByAssignee(@PathVariable("assigneeId") long assigneeId);

}