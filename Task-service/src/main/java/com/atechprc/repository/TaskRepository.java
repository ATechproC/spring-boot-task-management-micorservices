package com.atechprc.repository;

import com.atechprc.model.Task;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAssignedUserId(Long userId);

    Task findByTitle(@NotBlank(message = "Task title is required") String title);
}
