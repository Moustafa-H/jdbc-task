package org.example.jdbctask.integration;

import org.example.jdbctask.JdbcTaskApplication;
import org.example.jdbctask.entity.Course;
import org.example.jdbctask.repository.CourseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.MOCK,
        classes = JdbcTaskApplication.class)
@AutoConfigureMockMvc
public class CourseControllerIntegrationTest {
    @Autowired
    private MockMvc mvc;

    @Autowired
    private CourseRepository courseRepo;

    @BeforeEach
    void before() {
//        courseRepo.deleteAll();
        Course course = new Course();
        course.setId(5);
        course.setName("course name");
        course.setDescription("");
        course.setCredit(3);
        courseRepo.save(course);
    }

    @Test
    void getCourse() throws Exception {
        mvc.perform(get("/course/5")
                        .header("x-validation-report", true)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("course name"))
                .andExpect(jsonPath("$.credit").value(3));
    }
}
