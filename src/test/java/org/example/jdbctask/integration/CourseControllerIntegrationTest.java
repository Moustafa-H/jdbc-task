package org.example.jdbctask.integration;

import org.example.jdbctask.JdbcTaskApplication;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.MOCK,
        classes = JdbcTaskApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(locations = "classpath:application-integrationtest.properties")
public class CourseControllerIntegrationTest {
    @Autowired
    private MockMvc mvc;

    @Test
    void getCourseWithValidCourse() throws Exception {
        mvc.perform(get("/course/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("{\"id\":1,\"name\":\"Intro to Programming\",\"description\":\"Learn programming basics using Python.\",\"credit\":3,\"authors\":null}"));
    }

    @Test
    void getCourseWithInValidCourse() throws Exception {
        mvc.perform(get("/cojjurse/50"))
                .andExpect(status().isNotFound());
    }
}
