package com.example.assign_library.repository;

import com.example.assign_library.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    // Finds all loans for a specific member, sorted by newest first
    List<Loan> findByMemberIdOrderByLoanDateDesc(Long memberId);
}