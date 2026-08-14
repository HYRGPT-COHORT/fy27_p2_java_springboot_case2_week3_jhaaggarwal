package com.deloitte.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueView {

    private long issueId;
    private String title;
    private String description;
    private String priority; // string is safe regardless of enum encoding on the wire
    private String status;
    private String type;
    private long projectId;
    private long reporterId;
    private long assigneeId;

}