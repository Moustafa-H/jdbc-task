package org.example.jdbctask.integration;

import org.example.jdbctask.JdbcTaskApplication;
import org.example.jdbctask.entity.Author;
import org.example.jdbctask.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Date;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.MOCK,
        classes = JdbcTaskApplication.class)
@AutoConfigureMockMvc
//@TestPropertySource(locations = "classpath:application-integrationtest.properties")
public class AuthorControllerIntegrationTest {
    @Autowired
    private MockMvc mvc;

    @Autowired
    private AuthorRepository authorRepo;

    @BeforeEach
    void before() {
        authorRepo.deleteAll();
        Author author = new Author();
        author.setId(1);
        author.setName("author name");
        author.setEmail("author@example.com");
        author.setBirthdate(new Date());
        authorRepo.save(author);
    }

    @Test
    void getAuthorByEmail() throws Exception {
        mvc.perform(get("/author")
                        .param("email", "author@example.com")
                        .header("x-validation-report", true)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("author name"))
                .andExpect(jsonPath("$.email").value("author@example.com"));
    }
}
