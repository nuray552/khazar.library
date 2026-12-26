package com.example.demo.exception;

public class DuplicateIsbnException extends RuntimeException {
    public DuplicateIsbnException(String isbn) { super("Bu ISBN artıq mövcuddur: " + isbn); }
}
