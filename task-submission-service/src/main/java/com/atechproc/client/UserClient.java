package com.atechproc.client;

import com.atechproc.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "USER-SERVICE", url = "http://localhost:8081")
public interface UserClient {
    @GetMapping("${api.prefix}/users/profile")
    UserDto getUserProfileHandler(@RequestHeader("Authorization") String jwt);
}
