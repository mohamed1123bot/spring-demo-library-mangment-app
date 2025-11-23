package com.example.bookmanagement.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.bookmanagement.repository.BookRepository;
import com.example.bookmanagement.repository.AuthorRepository;
import com.example.bookmanagement.mappers.BookMapper;
import com.example.bookmanagement.dto.BookDto;
import com.example.bookmanagement.entities.Book;
import com.example.bookmanagement.entities.Author;
import com.example.bookmanagement.exception.AuthorNotFound;
import com.example.bookmanagement.exception.BookNotFound;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.bookMapper = bookMapper;
    }

    @Transactional(readOnly = true)
    public List<BookDto> getBooksByAuthor(String authorName) {
        return bookRepository.findByAuthor_Name(authorName).stream()
                .map(bookMapper::entityToDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<BookDto> getBooksByPagesGreaterThan(int pages) {
        return bookRepository.findByPagesGreaterThan(pages).stream()
                .map(bookMapper::entityToDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public BookDto getBookByTitle(String title) {
        return bookRepository.findByTitle(title)
                .map(bookMapper::entityToDto)
                .orElseThrow(() -> new BookNotFound("Book with title '" + title + "' not found"));
    }

    @Transactional
    public BookDto createBook(BookDto dto) {
        Book book = bookMapper.dtoToEntity(dto);
        Author author = authorRepository.findByName(dto.getAuthorName())
                .orElseThrow(() -> new AuthorNotFound("Author with name '" + dto.getAuthorName() + "' not found"));
        book.setAuthor(author);
        Book saved = bookRepository.save(book);
        return bookMapper.entityToDto(saved);
    }

    @Transactional
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFound("Book with id '" + id + "' not found"));
        bookRepository.delete(book);
    }

    @Transactional(readOnly = true)
    public List<BookDto> getAllBooks() {
        return bookRepository.findAll().stream().map(bookMapper::entityToDto).collect(Collectors.toList());
    }
}
