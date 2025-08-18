package org.example.jdbctask.service;

import lombok.RequiredArgsConstructor;
import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.entity.Course;
import org.example.jdbctask.mapper.CourseMapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@ConditionalOnExpression("'${course.source:db}'=='rest'")
public class RestCourseRetriever implements CourseRetriever {
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<CourseDTO> getCourses() {
        CourseDTO[] dtos = restTemplate
                .getForEntity("http://localhost:8081/courses", CourseDTO[].class)
                .getBody();
        return dtos != null ? List.of(dtos) : List.of();
    }
}
