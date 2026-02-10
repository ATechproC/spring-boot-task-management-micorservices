package com.atechproc.service;

import com.atechproc.dto.TaskSubmissionDto;
import com.atechproc.request.SubmitTask;
import org.apache.coyote.BadRequestException;

import java.util.List;

public interface ITaskSubmissionService {
    TaskSubmissionDto submitTask(Long taskId, String gitHubLink, String jwt) throws BadRequestException;
    TaskSubmissionDto getTaskSubmitById(Long submissionId);
    List<TaskSubmissionDto> getAllSubmitTasksByTaskId(Long taskId);
    TaskSubmissionDto acceptSubmittedTask(
            Long id, Long userId, Long taskId
    ) throws BadRequestException;
    TaskSubmissionDto denySubmittedTask(Long id,Long taskId, Long userId) throws BadRequestException;
}
