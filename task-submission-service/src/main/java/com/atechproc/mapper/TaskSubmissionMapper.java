package com.atechproc.mapper;

import com.atechproc.dto.TaskSubmissionDto;
import com.atechproc.model.TaskSubmission;
import jakarta.persistence.Column;

import java.util.List;

public class TaskSubmissionMapper {
    public static TaskSubmissionDto toDto(TaskSubmission submission) {
        TaskSubmissionDto submissionDto = new TaskSubmissionDto();
        submissionDto.setId(submission.getId());
        submissionDto.setTaskId(submission.getTaskId());
        submissionDto.setUserId(submission.getUserId());
        submissionDto.setGitHubLink(submission.getGitHubLink());
        submissionDto.setStatus(submission.getStatus().toString());

        return submissionDto;
    }

    public static List<TaskSubmissionDto> toDTOs(List<TaskSubmission> submissions) {
        return submissions.stream()
                .map(TaskSubmissionMapper::toDto).toList();
    }
}
