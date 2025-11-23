package com.example.bookmanagement.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.bookmanagement.repository.AuthorRepository;
import com.example.bookmanagement.mappers.AuthorMapper;
import com.example.bookmanagement.dto.AuthorDto;
import com.example.bookmanagement.entities.Author;
import com.example.bookmanagement.exception.AuthorNotFound;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    public AuthorService(AuthorRepository authorRepository, AuthorMapper authorMapper) {
        this.authorRepository = authorRepository;
        this.authorMapper = authorMapper;
    }

    @Transactional(readOnly = true)
    public AuthorDto getAuthorByName(String name) {
        return authorRepository.findByName(name)
                .map(authorMapper::entityToDto)
                .orElseThrow(() -> new AuthorNotFound("Author with name '" + name + "' not found"));
    }

    @Transactional(readOnly = true)
    public List<AuthorDto> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(authorMapper::entityToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public AuthorDto createAuthor(AuthorDto dto) {
        Author author = authorMapper.dtoToEntity(dto);
        Author saved = authorRepository.save(author);
        return authorMapper.entityToDto(saved);
    }
}
