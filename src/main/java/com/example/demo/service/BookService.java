package com.example.demo.service;

import com.example.demo.dto.BookResponse;
import com.example.demo.dto.CreateBookRequest;
import com.example.demo.entity.Book;
import com.example.demo.exception.BookNotFoundException;
import com.example.demo.exception.DuplicateIsbnException;
import com.example.demo.mapper.BookMapper;
import com.example.demo.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;
    private final BookMapper mapper;

    public BookService(BookRepository repository, BookMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public BookResponse create(CreateBookRequest request) {
        if (repository.existsByIsbn(request.isbn())) throw new DuplicateIsbnException(request.isbn());
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }

    public List<BookResponse> findAll() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    public BookResponse findById(Long id) {
        return mapper.toResponse(repository.findById(id).orElseThrow(() -> new BookNotFoundException(id)));
    }

    public Book findEntityById(Long id) {
        return repository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
    }

    public Book saveForm(String title, String author, String isbn, Integer pages) {
        if (repository.existsByIsbn(isbn)) throw new DuplicateIsbnException(isbn);
        return repository.save(new Book(title.trim(), author.trim(), isbn, pages, true));
    }
}
