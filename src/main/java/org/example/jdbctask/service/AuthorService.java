package org.example.jdbctask.service;

import org.example.jdbctask.dto.AuthorDTO;
import org.example.jdbctask.entity.Author;
import org.example.jdbctask.mapper.AuthorMapper;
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

    public AuthorDTO getAuthorByEmail(String email) {
        Author author = authorRepo.findByEmail(email);
        return AuthorMapper.INSTANCE.authorToDto(author);
    }
}
