package com.example.bookmanagement.exception;

public class BookNotFound extends RuntimeException {
    public BookNotFound(String message) { super(message); }
}
