package com.example.bookmanagement.mappers;

import org.springframework.stereotype.Component;
import com.example.bookmanagement.entities.Book;
import com.example.bookmanagement.dto.BookDto;

@Component
public class BookMapper {

    public BookDto entityToDto(Book book) {
        BookDto dto = new BookDto();
        dto.setTitle(book.getTitle());
        dto.setPages(book.getPages());
        if (book.getAuthor() != null) {
            dto.setAuthorName(book.getAuthor().getName());
        }
        return dto;
    }

    public Book dtoToEntity(BookDto dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setPages(dto.getPages());
        return book;
    }
}
