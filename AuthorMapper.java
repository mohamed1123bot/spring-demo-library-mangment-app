package com.example.bookmanagement.mappers;

import org.springframework.stereotype.Component;
import com.example.bookmanagement.entities.Author;
import com.example.bookmanagement.entities.Book;
import com.example.bookmanagement.dto.AuthorDto;
import com.example.bookmanagement.dto.BookDto;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class AuthorMapper {

    private final BookMapper bookMapper;

    public AuthorMapper(BookMapper bookMapper) {
        this.bookMapper = bookMapper;
    }

    public AuthorDto entityToDto(Author author) {
        AuthorDto dto = new AuthorDto();
        dto.setName(author.getName());
        dto.setBio(author.getBio());
        if (author.getBooks() != null) {
            List<BookDto> books = author.getBooks().stream()
                    .map(bookMapper::entityToDto)
                    .collect(Collectors.toList());
            dto.setBooks(books);
        }
        return dto;
    }

    public Author dtoToEntity(AuthorDto dto) {
        Author author = new Author();
        author.setName(dto.getName());
        author.setBio(dto.getBio());
        if (dto.getBooks() != null) {
            List<Book> books = dto.getBooks().stream()
                    .map(bookDto -> {
                        Book b = bookMapper.dtoToEntity(bookDto);
                        b.setAuthor(author);
                        return b;
                    })
                    .collect(Collectors.toList());
            author.setBooks(books);
        }
        return author;
    }
}
