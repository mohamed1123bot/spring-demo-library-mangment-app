package com.example.bookmanagement.exception;

public class AuthorNotFound extends RuntimeException {
    public AuthorNotFound(String message) { super(message); }
}
