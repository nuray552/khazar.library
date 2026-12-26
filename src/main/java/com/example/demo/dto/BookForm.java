package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class BookForm {
    @NotBlank(message = "Ad mütləqdir") @Size(max = 200, message = "Ad çox uzundur")
    private String title;
    @NotBlank(message = "Müəllif mütləqdir") private String author;
    @Pattern(regexp = "\\d{13}", message = "ISBN 13 rəqəmdən ibarət olmalıdır") private String isbn;
    @Min(value = 1, message = "Kitabda ən azı 1 səhifə olmalıdır") private Integer pages;

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public Integer getPages() { return pages; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setPages(Integer pages) { this.pages = pages; }
}
