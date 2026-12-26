package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private Integer pages;
    private boolean available;

    protected Book() { }

    public Book(String title, String author, String isbn, Integer pages, boolean available) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.pages = pages;
        this.available = available;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public Integer getPages() { return pages; }
    public boolean isAvailable() { return available; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setPages(Integer pages) { this.pages = pages; }
    public void setAvailable(boolean available) { this.available = available; }
}
