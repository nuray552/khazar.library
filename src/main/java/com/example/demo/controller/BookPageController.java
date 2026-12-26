package com.example.demo.controller;

import com.example.demo.dto.BookForm;
import com.example.demo.entity.Book;
import com.example.demo.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/books")
public class BookPageController {
    private final BookService service;

    public BookPageController(BookService service) { this.service = service; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("pageTitle", "Kitablar");
        model.addAttribute("books", service.findAll());
        return "books";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("book", service.findEntityById(id));
        return "book-details";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("book", new BookForm());
        return "book-form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("book") BookForm form, BindingResult result,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) return "book-form";
        try {
            service.saveForm(form.getTitle(), form.getAuthor(), form.getIsbn(), form.getPages());
        } catch (RuntimeException ex) {
            result.rejectValue("isbn", "duplicate", ex.getMessage());
            return "book-form";
        }
        redirectAttributes.addFlashAttribute("message", "Kitab saxlanıldı.");
        return "redirect:/books";
    }
}
