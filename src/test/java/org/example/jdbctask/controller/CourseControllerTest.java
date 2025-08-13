package org.example.jdbctask.controller;

import lombok.SneakyThrows;
import org.apache.coyote.Response;
import org.example.jdbctask.dto.AuthorDTO;
import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.entity.Course;
import org.example.jdbctask.service.CourseService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CourseControllerTest {
    private final CourseDTO dto = new CourseDTO(
            5,
            "test name",
            "",
            4);

    private final Page<CourseDTO> dtoPage = new PageImpl<>(List.of(dto));

    @Mock
    private CourseService courseService;

    @InjectMocks
    private CourseController courseController;

    @SneakyThrows
    @BeforeEach
    void before() {
        lenient().when(courseService.viewCourse(5)).thenReturn(dto);
        lenient().when(courseService.viewCourse(50)).thenThrow(new RuntimeException("not found"));
        lenient().when(courseService.addCourse(any(CourseDTO.class))).thenReturn(dto);
        lenient().when(courseService.deleteCourse(5)).thenReturn("deleted successfully");
        lenient().when(courseService.getTopRatedCourses(any(Integer.class))).thenReturn(List.of(dto));
        lenient().when(courseService.getPaginatedCourses(any(Integer.class), any(Integer.class))).thenReturn(dtoPage);
    }

    @Test
    void getCourseWithValidCourse() {
        ResponseEntity<CourseDTO> result = courseController.getCourse(5);

        assertNotNull(result.getBody());
        assertEquals(dto, result.getBody());
    }

    @Test
    void getCourseWithInValidCourse() {
        ResponseEntity<CourseDTO> result = courseController.getCourse(50);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertNull(result.getBody());
    }

    @Test
    void addCourse() {
        ResponseEntity<CourseDTO> result = courseController.addCourse(
                dto.getId(),
                dto.getName(),
                dto.getDescription(),
                dto.getCredit()
        );

        assertNotNull(result.getBody());
        assertEquals(dto, result.getBody());
    }

    @Test
    void updateCourse() {
        ResponseEntity<CourseDTO> result = courseController.updateCourse(
                dto.getId(),
                dto.getName(),
                dto.getDescription(),
                dto.getCredit()
        );

        assertNotNull(result.getBody());
        assertEquals(dto, result.getBody());
    }

    @Test
    void updateCourseWithInValidCourse() {
        ResponseEntity<CourseDTO> result = courseController.updateCourse(
                50,
                "any",
                "",
                1
        );

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertNull(result.getBody());
    }

    @Test
    void deleteCourse() {
        ResponseEntity<String> result = courseController.deleteCourse(5);

        assertNotNull(result.getBody());
        assertEquals("deleted successfully", result.getBody());
    }

    @Test
    void getRecommendedCourses() {
        ResponseEntity<List<CourseDTO>> result = courseController.getRecommendedCourses();

        assertNotNull(result.getBody());
        assertEquals(dto, result.getBody().getFirst());
    }

    @Test
    void getPaginatedCourses() {
        ResponseEntity<Page<CourseDTO>> result = courseController.getPaginatedCourses(0);

        assertNotNull(result.getBody());
        assertEquals(dtoPage, result.getBody());
    }
}
