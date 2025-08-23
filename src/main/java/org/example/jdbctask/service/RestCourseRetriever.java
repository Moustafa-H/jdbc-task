package org.example.jdbctask.service;

import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.client.CourseClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//@RequiredArgsConstructor
@ConditionalOnExpression("'${course.source:db}'=='rest'")
public class RestCourseRetriever implements CourseRetriever {
    private final CourseClient courseClient;

    @Autowired
    public RestCourseRetriever(CourseClient courseClient) {
        this.courseClient = courseClient;
    }

    @Override
    public List<CourseDTO> getCourses() {
        return courseClient.getCourses();
    }
}
