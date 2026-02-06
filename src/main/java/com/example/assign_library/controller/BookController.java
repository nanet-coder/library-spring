


package com.example.assign_library.controller;

import com.example.assign_library.entity.Book;
import com.example.assign_library.service.BookService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    // EVERYONE can see the list
    @GetMapping
    public String list(Model model, @RequestParam(name = "keyword", required = false) String keyword) {
        List<Book> books = service.searchBooks(keyword);
        model.addAttribute("books", books);
        model.addAttribute("keyword", keyword);
        return "books/list";
    }

    // ONLY LIBRARIAN can see the "New Book" form
    @PreAuthorize("hasRole('LIBRARIAN')")
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/form";
    }

    // ONLY LIBRARIAN can see the "Edit" form
    @PreAuthorize("hasRole('LIBRARIAN')")
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", service.findById(id));
        return "books/form";
    }

    // ONLY LIBRARIAN can save data
    @PreAuthorize("hasRole('LIBRARIAN')")
    @PostMapping("/save")
    public String save(@ModelAttribute("book") Book book) {
        service.save(book);
        return "redirect:/books";
    }

    // ONLY LIBRARIAN can delete
    @PreAuthorize("hasRole('LIBRARIAN')")
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/books";
    }
}