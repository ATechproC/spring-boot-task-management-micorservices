package com.atechproc.dto;
import lombok.Data;

@Data
public class TaskSubmissionDto {
    private Long id;
    private Long taskId;
    private Long userId;
    private String gitHubLink;
    private String status;
    private String submissionTime;
}
