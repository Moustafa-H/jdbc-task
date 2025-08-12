package org.example.jdbctask.controller;

import lombok.SneakyThrows;
import org.example.jdbctask.dto.AuthorDTO;
import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.service.CourseService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CourseControllerTest {
    @Mock
    private CourseService courseService;

    @InjectMocks
    private CourseController courseController;

    @SneakyThrows
    @BeforeEach
    void before() {
        CourseDTO dto = new CourseDTO(
                5,
                "test name",
                "",
                4,
                new ArrayList<AuthorDTO>());

        when(courseService.viewCourse(5)).thenReturn(dto);
        when(courseService.viewCourse(50)).thenThrow();
    }

    @Test
    void getCourseWithValidCourse() {

    }
}
