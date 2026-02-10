package com.atechproc.client;

import com.atechproc.dto.TaskDto;
import com.atechproc.response.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "TASK-SERVICE", url = "http://localhost:8082")
public interface TaskClient {
    @GetMapping("${api.prefix}/tasks/{id}")
    TaskDto getTaskHandler(@PathVariable Long id);
}
