package com.example.assign_library.repository;

import com.example.assign_library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // 1. For the Search Bar
    @Query("SELECT b FROM Book b WHERE b.title LIKE %:keyword% OR b.author LIKE %:keyword%")
    List<Book> search(@Param("keyword") String keyword);

    // 2. For Availability Checking (returns books NOT in an active loan)
    @Query("SELECT b FROM Book b WHERE b.id NOT IN " +
            "(SELECT l.book.id FROM Loan l WHERE l.returned = false)")
    List<Book> findAvailableBooks();
}