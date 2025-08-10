package org.example.jdbctask.service;

import org.example.jdbctask.dto.AuthorDTO;
import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.entity.Author;
import org.example.jdbctask.repository.AuthorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuthorServiceTest {
    @Mock
    private AuthorRepository authorRepo;

    @InjectMocks
    private AuthorService authorService;

    @Test
    void getAuthorByEmail() {
        AuthorDTO dto = new AuthorDTO(
                1,
                "author name",
                "author@example.com",
                new Date(),
                new ArrayList<CourseDTO>());

        Author author = new Author();
        author.setId(1);
        author.setName("author name");
        author.setEmail("author@example.com");
        author.setBirthdate(new Date());

        when(authorRepo.findByEmail(any(String.class))).thenReturn(author);

        AuthorDTO result = authorService.getAuthorByEmail("");

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
        assertEquals(dto.getName(), result.getName());
        assertEquals(dto.getEmail(), result.getEmail());
    }
}
