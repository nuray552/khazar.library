package com.example.demo.mapper;

import com.example.demo.dto.BookResponse;
import com.example.demo.dto.CreateBookRequest;
import com.example.demo.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public Book toEntity(CreateBookRequest request) {
        return new Book(request.title().trim(), request.author().trim(), request.isbn(), request.pages(), true);
    }

    public BookResponse toResponse(Book book) {
        return new BookResponse(book.getId(), book.getTitle(), book.getAuthor(), book.isAvailable(), book.getPages());
    }
}
