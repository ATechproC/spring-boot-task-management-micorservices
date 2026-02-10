package com.atechproc.dto;

import com.atechproc.enums.TASK_STATUS;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class TaskDto {
    private Long id;
    private String title;
    private String description;
    private String image;
    private Long assignedUserId;
    private List<String> tags;
    private TASK_STATUS status;
    private LocalDateTime deadline;
    private LocalDateTime createdAt;
}
