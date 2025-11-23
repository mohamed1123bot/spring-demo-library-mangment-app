package com.example.bookmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookmanagement.entities.Author;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    Optional<Author> findByName(String name);
}
