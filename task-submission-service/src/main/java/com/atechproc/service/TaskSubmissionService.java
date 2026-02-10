package com.atechproc.service;

import com.atechproc.client.TaskClient;
import com.atechproc.client.UserClient;
import com.atechproc.dto.TaskDto;
import com.atechproc.dto.TaskSubmissionDto;
import com.atechproc.dto.UserDto;
import com.atechproc.enums.TASK_STATUS;
import com.atechproc.exception.ResourceNotFoundException;
import com.atechproc.mapper.TaskSubmissionMapper;
import com.atechproc.model.TaskSubmission;
import com.atechproc.repository.TaskSubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskSubmissionService implements ITaskSubmissionService {

    private final TaskSubmissionRepository submissionRepository;
    private final UserClient userClient;
    private final TaskClient taskClient;

    @Override
    @PreAuthorize("hasRole('CUSTOMER')")
    public TaskSubmissionDto submitTask(Long taskId, String gitHubLink, String jwt
    ) throws BadRequestException {
        TaskDto task = taskClient.getTaskHandler(taskId);
        UserDto user = userClient.getUserProfileHandler(jwt);

        if(!task.getAssignedUserId().equals(user.getId())) {
            throw new BadRequestException("Bad Request");
        }

        TaskSubmission submission = new TaskSubmission();
        submission.setTaskId(task.getId());
        submission.setUserId(user.getId());
        submission.setGitHubLink(gitHubLink);

        TaskSubmission savedSubmission = submissionRepository.save(submission);

        return TaskSubmissionMapper.toDto(savedSubmission);
    }

    @Override
    public TaskSubmissionDto getTaskSubmitById(Long submissionId) {
        TaskSubmission submission = findSubmissionTask(submissionId);
        return TaskSubmissionMapper.toDto(submission);
    }

    @Override
    public List<TaskSubmissionDto> getAllSubmitTasksByTaskId(Long taskId) {
        List<TaskSubmission> submissions = submissionRepository.findByTaskId(taskId);
        return TaskSubmissionMapper.toDTOs(submissions);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public TaskSubmissionDto acceptSubmittedTask(
            Long id, Long userId, Long taskId
    ) throws BadRequestException {

        TaskSubmission submission = findSubmissionTask(id);

        if(!submission.getUserId().equals(userId) ||
                !submission.getTaskId().equals(taskId)) {
            throw new BadRequestException("Bad request");
        }

        submission.setStatus(TASK_STATUS.ACCEPTED);

        TaskSubmission savedSubmission = submissionRepository.save(submission);

        return TaskSubmissionMapper.toDto(savedSubmission);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public TaskSubmissionDto denySubmittedTask(Long id,Long taskId, Long userId
    ) throws BadRequestException {
        TaskSubmission submission = findSubmissionTask(id);

        if(!submission.getUserId().equals(userId) ||
                !submission.getTaskId().equals(taskId)) {
            throw new BadRequestException("Bad request");
        }

        submission.setStatus(TASK_STATUS.DECLINED);

        TaskSubmission savedSubmission = submissionRepository.save(submission);

        return TaskSubmissionMapper.toDto(savedSubmission);
    }

    private TaskSubmission findSubmissionTask(Long submissionId) {
        return submissionRepository.findById(submissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found with Id " + submissionId));
    }
}
