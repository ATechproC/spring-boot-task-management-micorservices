package com.atechproc.request;

import jakarta.persistence.Column;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UpdateTaskSubmissionRequest {
    private Long taskId;
    private Long userId;
    private String gitHubLink;
}
