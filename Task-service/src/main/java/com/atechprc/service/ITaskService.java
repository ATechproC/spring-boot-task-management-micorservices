package com.atechprc.service;

import com.atechprc.dto.TaskDto;
import com.atechprc.enums.TASK_STATUS;
import com.atechprc.model.Task;
import com.atechprc.request.CreateTaskRequest;
import com.atechprc.request.UpdateTaskRequest;
import org.apache.coyote.BadRequestException;

import java.util.List;

public interface ITaskService {

    TaskDto getTaskById(Long id);

    TaskDto createTask(CreateTaskRequest request);

    List<TaskDto> getAllTasks(TASK_STATUS status);

    List<TaskDto> getTaskByAssignedUserId(Long userId);

    TaskDto updateTask(Long taskId,UpdateTaskRequest request, Long userId) throws BadRequestException;

    void deleteTask(Long id, Long userId) throws BadRequestException;

    TaskDto assignTaskToUser(Long taskId, Long userId) throws BadRequestException;

    TaskDto completeTask(Long taskId, Long userId) throws BadRequestException;
}
