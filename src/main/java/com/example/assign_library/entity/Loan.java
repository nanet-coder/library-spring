package com.example.assign_library.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    private LocalDate loanDate;
    private LocalDate dueDate;    // Add this to prevent 500 errors in the UI
    private LocalDate returnDate;
    private boolean returned;

    // Lombok @Data creates isReturned() automatically for booleans.
    // If you manually write it, ensure it matches exactly:
    public boolean isReturned() {
        return returned;
    }
}