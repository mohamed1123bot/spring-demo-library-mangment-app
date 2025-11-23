package com.example.bookmanagement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.example.bookmanagement.service.AuthorService;
import com.example.bookmanagement.dto.AuthorDto;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) { this.authorService = authorService; }

    @PostMapping
    public ResponseEntity<AuthorDto> createAuthor(@Valid @RequestBody AuthorDto dto) {
        return ResponseEntity.ok(authorService.createAuthor(dto));
    }

    @GetMapping("/by-name")
    public ResponseEntity<AuthorDto> getAuthorByName(@RequestParam String name) {
        AuthorDto dto = authorService.getAuthorByName(name);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<AuthorDto>> getAllAuthors() {
        return ResponseEntity.ok(authorService.getAllAuthors());
    }
}
