package com.atechprc.controller;

import com.atechprc.dto.TaskDto;
import com.atechprc.enums.TASK_STATUS;
import com.atechprc.model.Task;
import com.atechprc.request.CreateTaskRequest;
import com.atechprc.request.UpdateTaskRequest;
import com.atechprc.response.ApiResponse;
import com.atechprc.service.ITaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final ITaskService taskService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getTaskHandler(@PathVariable Long id) {
        TaskDto task = taskService.getTaskById(id);
        return ResponseEntity.ok(new ApiResponse("Success", task));
    }

     @PostMapping("/create")
    public ResponseEntity<ApiResponse> createTaskHandler(
             @Valid
             @RequestBody
             CreateTaskRequest request
    ) {
        TaskDto task = taskService.createTask(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Task created successfully",  task));
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAllTasksHandler(
            @RequestParam(required = false) TASK_STATUS status
            ) {
        List<TaskDto> tasks = taskService.getAllTasks(status);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Success", tasks));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse> getTaskByAssignedUserId(
            @PathVariable Long userId) {
        List<TaskDto> tasks = taskService.getTaskByAssignedUserId(userId);
        return ResponseEntity.ok(new ApiResponse("Success", tasks));
    }

    @PutMapping("/update/{id}/user/{userId}")
    public ResponseEntity<ApiResponse> updateTask(
            @PathVariable Long taskId,
            @RequestBody UpdateTaskRequest request,
            @PathVariable Long userId
    ) throws BadRequestException {
        TaskDto task = taskService.updateTask(taskId, request, userId);
        return ResponseEntity.ok(new ApiResponse("Task updated successfully", task));
    }

    @DeleteMapping("/delete/{taskId}/user/{userId}")
    public ResponseEntity<ApiResponse> deleteTask(
            @PathVariable Long taskId,
            @PathVariable Long userId
    ) throws BadRequestException {
        taskService.deleteTask(taskId, userId);
        return ResponseEntity.ok(new ApiResponse("Success", null));
    }

    @PutMapping("/assign-task/{taskId}/user/{userId}")
    public ResponseEntity<ApiResponse> assignTaskToUserHandler(
            @PathVariable Long taskId,
            @PathVariable Long userId
    ) throws BadRequestException {
        TaskDto task = taskService.assignTaskToUser(taskId, userId);
        return ResponseEntity.ok(new ApiResponse("Task assigned successfully", null));
    }

    @PutMapping("/complete-task/{taskId}/user/{userId}")
    public ResponseEntity<ApiResponse> completeTaskHandler(
            @PathVariable Long taskId,
            @PathVariable Long userId
    ) throws BadRequestException {
        TaskDto task = taskService.completeTask(taskId, userId);
        return ResponseEntity.ok(new ApiResponse("Task completed successfully", null));
    }
}
