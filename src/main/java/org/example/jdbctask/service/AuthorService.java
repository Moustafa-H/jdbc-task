package org.example.jdbctask.service;

import org.example.jdbctask.entity.Author;
import org.example.jdbctask.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {
    private AuthorRepository authorRepo;

    @Autowired
    public void setAuthorRepo(AuthorRepository authorRepo) {
        this.authorRepo = authorRepo;
    }

    public Author getAuthorByEmail(String email) {
        return authorRepo.findByEmail(email);
    }
}
