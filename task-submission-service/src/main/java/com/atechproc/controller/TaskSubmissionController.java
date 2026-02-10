package com.atechproc.controller;

import com.atechproc.dto.TaskSubmissionDto;
import com.atechproc.response.ApiResponse;
import com.atechproc.service.ITaskSubmissionService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${api.prefix}/submissions")
@RequiredArgsConstructor
public class TaskSubmissionController {

    private final ITaskSubmissionService submissionService;

    @PostMapping("/submit")
    public ResponseEntity<ApiResponse> submitTaskHandler(
            @PathVariable Long taskId,
            @RequestParam("link") String link,
            @RequestHeader("Authorization") String jwt
    ) throws BadRequestException {

        TaskSubmissionDto submission = submissionService.submitTask(taskId, link, jwt);

        return ResponseEntity.ok(new ApiResponse("Task submitted successfully", submission));
    }

    @GetMapping("/{submissionId}")
    public ResponseEntity<ApiResponse> getTaskSubmitByIdHandler(
            @PathVariable Long submissionId
    ) {

        TaskSubmissionDto submission = submissionService.getTaskSubmitById(submissionId);

        return ResponseEntity.ok(new ApiResponse("Success", submission));
    }

    @PutMapping("/accept/{id}/task/{taskId}/user/{userId}")
    public ResponseEntity<ApiResponse> acceptSubmittedTaskHandler(
            @PathVariable Long id,
            @PathVariable Long userId,
            @PathVariable Long taskId
    ) throws BadRequestException {

        TaskSubmissionDto submission = submissionService.acceptSubmittedTask(id, userId, taskId);

        return ResponseEntity.ok(new ApiResponse("Task accepted", submission));
    }

    @PostMapping("/decline/{id}/task/{taskId}/user/{userId}")
    public ResponseEntity<ApiResponse> denySubmittedTaskHandler(
            @PathVariable Long id,
            @PathVariable Long userId,
            @PathVariable Long taskId
    ) throws BadRequestException {

        TaskSubmissionDto submission = submissionService.denySubmittedTask(id, taskId, userId);

        return ResponseEntity.ok(new ApiResponse("Task denied", submission));
    }

}
