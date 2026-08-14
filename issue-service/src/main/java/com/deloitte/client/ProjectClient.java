package com.deloitte.client;

import com.deloitte.dto.ProjectView;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PROJECT-SERVICE")
public interface ProjectClient {
	
    @GetMapping("/api/projects/{projectId}")
    ProjectView getProject(@PathVariable("projectId") long projectId);

}