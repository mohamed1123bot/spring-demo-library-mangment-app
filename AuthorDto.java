package com.example.bookmanagement.dto;

import java.util.List;

public class AuthorDto {
    private String name;
    private String bio;
    private List<BookDto> books;

    public AuthorDto() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public List<BookDto> getBooks() { return books; }
    public void setBooks(List<BookDto> books) { this.books = books; }
}
