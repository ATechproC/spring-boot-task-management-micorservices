package com.atechprc.client;

import com.atechprc.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "USER-SERVICE", url = "http://localhost:8081")
public interface UserClient {
    @GetMapping("${api.prefix}/users/{userId}")
    UserDto getUserById(@PathVariable("userId") Long id);
}
