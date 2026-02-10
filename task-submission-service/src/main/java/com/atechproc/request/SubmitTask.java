package com.atechproc.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SubmitTask {
    @NotNull(message = "task Id is required")
    private Long taskId;

    @NotNull(message = "User Id is required")
    private Long userId;

    @NotBlank(message = "GitHub link is required")
    private String gitHubLink;
}
