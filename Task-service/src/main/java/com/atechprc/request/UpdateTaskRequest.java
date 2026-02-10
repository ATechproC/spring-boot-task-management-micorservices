package com.atechprc.request;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UpdateTaskRequest {
    private String title;
    private String description;
    private String image;
    private LocalDateTime deadline;
}
