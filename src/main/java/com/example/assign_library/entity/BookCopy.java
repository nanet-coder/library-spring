//package com.example.assign_library.entity;
//
//import jakarta.persistence.*;
//
//@Entity
//public class BookCopy {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String barcode;
//
//    @Enumerated(EnumType.STRING)
//    private BookStatus status;
//
//    @ManyToOne
//    private Book book;
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getBarcode() {
//        return barcode;
//    }
//
//    public void setBarcode(String barcode) {
//        this.barcode = barcode;
//    }
//
//    public BookStatus getStatus() {
//        return status;
//    }
//
//    public void setStatus(BookStatus status) {
//        this.status = status;
//    }
//
//    public Book getBook() {
//        return book;
//    }
//
//    public void setBook(Book book) {
//        this.book = book;
//    }
//}
//
