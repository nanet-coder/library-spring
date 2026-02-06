package com.example.assign_library.service;

import com.example.assign_library.entity.Book;
import com.example.assign_library.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService { // Name matches file

    private final BookRepository repo;

    public BookService(BookRepository repo) { // Constructor matches class
        this.repo = repo;
    }

    public List<Book> findAll() { return repo.findAll(); }

    public void save(Book book) { repo.save(book); }

    public Book findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public void delete(Long id) { repo.deleteById(id); }

    // Search and Availability methods we added earlier
    public List<Book> searchBooks(String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return repo.search(keyword);
        }
        return repo.findAll();
    }

    public List<Book> findAvailableBooks() {
        return repo.findAvailableBooks();
    }
}