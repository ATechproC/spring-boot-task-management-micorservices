package com.atechprc.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class CreateTaskRequest {

    @NotBlank(message = "Task title is required")
    private String title;

    @NotBlank(message = "Task description is required")
    private String description;

    @NotBlank(message = "Task image is required")
    private String image;

     private List<String> tags;

     @NotNull(message = "Task deadline is required")
    private LocalDateTime deadline;
}
