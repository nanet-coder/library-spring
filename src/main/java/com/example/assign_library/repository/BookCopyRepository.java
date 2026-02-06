//package com.example.assign_library.repository;
//
//import com.example.assign_library.entity.Book;
//import com.example.assign_library.entity.BookCopy;
//import com.example.assign_library.entity.BookStatus;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.List;
//
//public interface BookCopyRepository extends JpaRepository<BookCopy, Long> {
//    List<BookCopy> findByBookAndStatus(Book book, BookStatus status);
//}
