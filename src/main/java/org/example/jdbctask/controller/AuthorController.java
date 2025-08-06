package org.example.jdbctask.controller;

import org.example.jdbctask.repository.AuthorRepository;
import org.example.jdbctask.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthorController {
    private AuthorService authorService;

    @Autowired
    public void setAuthorService(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping("author")
    public String getAuthor(@RequestParam String email) {
        return authorService.getAuthorByEmail(email).toString();
    }
}
