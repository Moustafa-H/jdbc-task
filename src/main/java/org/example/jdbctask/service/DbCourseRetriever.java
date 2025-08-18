package org.example.jdbctask.service;

import lombok.RequiredArgsConstructor;
import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.entity.Course;
import org.example.jdbctask.mapper.CourseMapper;
import org.example.jdbctask.repository.CourseRepository;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@ConditionalOnExpression("'${course.source:db}'=='db'")
@RequiredArgsConstructor
public class DbCourseRetriever implements CourseRetriever {
    private final CourseRepository courseRepo;

    @Override
    public List<CourseDTO> getCourses() {
        List<Course> courses = courseRepo.findAll();

        return CourseMapper.INSTANCE.coursesToDtos(courses);
    }
}
