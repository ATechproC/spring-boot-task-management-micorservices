package com.atechprc.service;

import com.atechprc.client.UserClient;
import com.atechprc.dto.TaskDto;
import com.atechprc.dto.UserDto;
import com.atechprc.enums.TASK_STATUS;
import com.atechprc.enums.USER_ROLE;
import com.atechprc.exception.AlreadyExistsException;
import com.atechprc.exception.ResourceNotFoundException;
import com.atechprc.mapper.TaskMapper;
import com.atechprc.model.Task;
import com.atechprc.repository.TaskRepository;
import com.atechprc.request.CreateTaskRequest;
import com.atechprc.request.UpdateTaskRequest;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService implements ITaskService {

    private final TaskRepository taskRepository;
    private final UserClient userClient;

    @Override
    public TaskDto getTaskById(Long id) {
        Task task = findTaskById(id);
        return TaskMapper.toDto(task);
    }

    private Task findTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id " + id));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public TaskDto createTask(CreateTaskRequest request) {

        Task existingTask = taskRepository.findByTitle(request.getTitle());

        if(existingTask != null) {
            throw new AlreadyExistsException("Task already exists!");
        }

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setImage(request.getImage());
        task.setDeadline(request.getDeadline());
        task.setTags(request.getTags());

        Task savedTask = taskRepository.save(task);

        return TaskMapper.toDto(savedTask);
    }

    @Override
    public List<TaskDto> getAllTasks(TASK_STATUS status) {

        List<Task> tasks = taskRepository.findAll();

        List<Task> filteredTasks = tasks.stream()
                .filter(task ->
                        status == null || task.getStatus().equals(status)
                ).toList();

        return TaskMapper.toDTOs(filteredTasks);
    }

    @Override
    public List<TaskDto> getTaskByAssignedUserId(Long userId) {
        List<Task> tasks = taskRepository.findByAssignedUserId(userId);
        return TaskMapper.toDTOs(tasks);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public TaskDto updateTask(Long taskId, UpdateTaskRequest request, Long userId)
            throws BadRequestException
    {
        Task task = findTaskById(taskId);

        if(!task.getAssignedUserId().equals(userId)) {
            throw new BadRequestException("Bad request");
        }

        if(request.getTitle() != null) {
            task.setTitle(request.getTitle());
        }

        if(request.getDeadline() != null) {
            task.setDescription(request.getDescription());
        }

        if(request.getImage() != null) {
            task.setImage(request.getImage());
        }

        if(request.getDeadline() != null) {
            request.setDeadline(request.getDeadline());
        }

        Task savedTask = taskRepository.save(task);

        return TaskMapper.toDto(savedTask);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteTask(Long id, Long userId)
            throws BadRequestException {
        Task task = findTaskById(id);

        if(!task.getAssignedUserId().equals(userId)) {
            throw new BadRequestException("Bad request");
        }

        taskRepository.deleteById(id);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public TaskDto assignTaskToUser(Long taskId, Long userId) throws BadRequestException {
        Task task = findTaskById(taskId);

        UserDto user = userClient.getUserById(userId);

        if(user.getRole().equals(USER_ROLE.ROLE_ADMIN.toString())) {
            throw new BadRequestException("This user cannot be assigned to a task");
        }

        task.setAssignedUserId(userId);
        task.setStatus(TASK_STATUS.ASSIGNED);

        Task savedTask = taskRepository.save(task);
        return TaskMapper.toDto(savedTask);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public TaskDto completeTask(Long taskId, Long userId) throws BadRequestException {
        Task task = findTaskById(taskId);

        if(!task.getAssignedUserId().equals(userId)) {
            throw new BadRequestException("Bad request");
        }

        task.setStatus(TASK_STATUS.DONE);
        Task savedTask = taskRepository.save(task);

        return TaskMapper.toDto(savedTask);
    }
}
