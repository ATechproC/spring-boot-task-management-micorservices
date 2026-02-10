package com.atechprc.mapper;

import com.atechprc.dto.TaskDto;
import com.atechprc.model.Task;

import java.util.List;

public class TaskMapper {
    public static TaskDto toDto(Task task) {
        TaskDto taskDto = new TaskDto();
        taskDto.setId(task.getId());
        taskDto.setImage(task.getImage());
        taskDto.setDeadline(task.getDeadline());
        taskDto.setTitle(task.getTitle());
        taskDto.setDeadline(task.getDeadline());
        taskDto.setTags(task.getTags());
        taskDto.setCreatedAt(task.getCreatedAt());
        taskDto.setAssignedUserId(task.getAssignedUserId());
        taskDto.setStatus(task.getStatus());
        return taskDto;
    }

    public static List<TaskDto> toDTOs(List<Task> tasks) {
        return tasks.stream()
                .map(TaskMapper::toDto)
                .toList();
    }
}
