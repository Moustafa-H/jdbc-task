package org.example.jdbctask.controller;

import org.example.jdbctask.dto.AuthorDTO;
import org.example.jdbctask.service.AuthorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuthorControllerTest {
    private AuthorDTO dto = new AuthorDTO(
            2,
            "bob",
            "bob@example.com",
            new Date()
    );

    @Mock
    private AuthorService authorService;

    @InjectMocks
    private AuthorController authorController;

    @BeforeEach
    void before() {
        when(authorService.getAuthorByEmail(any(String.class))).thenReturn(dto);
    }

    @Test
    void getAuthor() {
        ResponseEntity<AuthorDTO> result = authorController.getAuthor("bob@example.com");
        assertNotNull(result.getBody());
        assertEquals(dto, result.getBody());
    }
}
