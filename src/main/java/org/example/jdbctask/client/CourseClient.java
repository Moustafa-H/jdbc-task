package org.example.jdbctask.client;

import org.example.jdbctask.dto.CourseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "CourseClient", url = "http://localhost:8081")
public interface CourseClient {
    @GetMapping("/courses")
    List<CourseDTO> getCourses();
}
