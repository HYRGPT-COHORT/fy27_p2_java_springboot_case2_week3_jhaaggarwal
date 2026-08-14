package com.deloitte;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@SpringBootApplication
@EnableFeignClients				// issue-service resolves project/user details
public class IssueServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(IssueServiceApplication.class, args);
	}
	
	@Bean
    OpenAPI issueServiceOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Issue Service")
                .description("ITS Issue Microservice")
                .version("1.0"));
    }
	
}
