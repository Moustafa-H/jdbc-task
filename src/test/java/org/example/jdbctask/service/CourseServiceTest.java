package org.example.jdbctask.service;

import org.example.jdbctask.dto.AuthorDTO;
import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.entity.Course;
import org.example.jdbctask.repository.CourseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class CourseServiceTest {
    @Mock
    private CourseRepository courseRepo;

    @InjectMocks
    private CourseService courseService;

    @Test
    void addCourse() {
        CourseDTO dto = new CourseDTO(
                5,
                "test name",
                "",
                4,
                new ArrayList<AuthorDTO>());

        Course course = new Course();
        course.setId(5);
        course.setName("test name");
        course.setDescription("");
        course.setCredit(4);

        when(courseRepo.save(any(Course.class))).thenReturn(course);

        CourseDTO result = courseService.addCourse(dto);

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
        assertEquals(dto.getName(), result.getName());
        assertEquals(dto.getDescription(), result.getDescription());
        assertEquals(dto.getCredit(), result.getCredit());
    }

    @Test
    void viewCourseWithValidCourse() throws Exception {
        CourseDTO dto = new CourseDTO(
                5,
                "test name",
                "",
                4,
                new ArrayList<AuthorDTO>());

        Course course = new Course();
        course.setId(5);
        course.setName("test name");
        course.setDescription("");
        course.setCredit(4);

        when(courseRepo.findById(any(Integer.class))).thenReturn(Optional.of(course));

        CourseDTO result = courseService.viewCourse(5);

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
        assertEquals(dto.getName(), result.getName());
        assertEquals(dto.getDescription(), result.getDescription());
        assertEquals(dto.getCredit(), result.getCredit());
    }

    @Test
    void viewCourseWithInvalidCourse() throws Exception {
        when(courseRepo.findById(any(Integer.class))).thenReturn(Optional.empty());

        Exception thrown = assertThrows(
                Exception.class,
                () -> courseService.viewCourse(50)
        );

        assertTrue(thrown.getMessage().contains("not found"));
    }

    @Test
    void deleteCourse() {
        doNothing().when(courseRepo).deleteById(any(Integer.class));
        String result = courseService.deleteCourse(1);
        assertEquals("deleted successfully", result);
    }

    @Test
    void getTopRatedCourses() {
        CourseDTO dto1 = new CourseDTO(
                5,
                "test name",
                "",
                4,
                new ArrayList<AuthorDTO>());

        CourseDTO dto2 = new CourseDTO(
                6,
                "course 2",
                "",
                3,
                new ArrayList<AuthorDTO>());

        Course course1 = new Course();
        course1.setId(5);
        course1.setName("test name");
        course1.setDescription("");
        course1.setCredit(4);

        Course course2 = new Course();
        course2.setId(6);
        course2.setName("course 2");
        course2.setDescription("");
        course2.setCredit(3);

        List<Course> courses = List.of(course1, course2);
        List<CourseDTO> dtos = List.of(dto1, dto2);

        when(courseRepo.findAll()).thenReturn(courses);

        List<CourseDTO> result = courseService.getTopRatedCourses(2);

        assertNotNull(result);
        assertEquals(dtos.get(0).getId(), result.get(0).getId());
        assertEquals(dtos.get(1).getId(), result.get(1).getId());
        assertEquals(dtos.get(0).getName(), result.get(0).getName());
        assertEquals(dtos.get(1).getName(), result.get(1).getName());
        assertEquals(dtos.get(0).getCredit(), result.get(0).getCredit());
        assertEquals(dtos.get(1).getCredit(), result.get(1).getCredit());
    }

    @Test
    void getPaginatedCourses() {
        CourseDTO dto1 = new CourseDTO(
                5,
                "test name",
                "",
                4,
                new ArrayList<AuthorDTO>());

        CourseDTO dto2 = new CourseDTO(
                6,
                "course 2",
                "",
                3,
                new ArrayList<AuthorDTO>());

        Course course1 = new Course();
        course1.setId(5);
        course1.setName("test name");
        course1.setDescription("");
        course1.setCredit(4);

        Course course2 = new Course();
        course2.setId(6);
        course2.setName("course 2");
        course2.setDescription("");
        course2.setCredit(3);

        List<Course> courses = List.of(course1, course2);
        List<CourseDTO> dtos = List.of(dto1, dto2);

        Page<Course> coursePage = new PageImpl<>(courses);

        when(courseRepo.findAll(any(PageRequest.class))).thenReturn(coursePage);

        Page<CourseDTO> result = courseService.getPaginatedCourses(0, 1);

        assertEquals(dto1.getId(), result.get().toList().get(0).getId());
        assertEquals(dto1.getName(), result.get().toList().get(0).getName());
        assertEquals(dto1.getCredit(), result.get().toList().get(0).getCredit());
        assertEquals(dto2.getId(), result.get().toList().get(1).getId());
        assertEquals(dto2.getName(), result.get().toList().get(1).getName());
        assertEquals(dto2.getCredit(), result.get().toList().get(1).getCredit());
    }
}
