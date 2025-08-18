package org.example.jdbctask.controller;

import lombok.RequiredArgsConstructor;
import org.example.jdbctask.dto.AuthorDTO;
import org.example.jdbctask.repository.AuthorRepository;
import org.example.jdbctask.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService authorService;

    @GetMapping("author")
    public ResponseEntity<AuthorDTO> getAuthor(@RequestBody String email) {
        AuthorDTO dto = authorService.getAuthorByEmail(email);
        return ResponseEntity.ok(dto);
    }
}
