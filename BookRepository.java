package com.example.bookmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookmanagement.entities.Book;
import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthor_Name(String authorName);
    List<Book> findByPagesGreaterThan(int pages);
    Optional<Book> findByTitle(String title);
}
