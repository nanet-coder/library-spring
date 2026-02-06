package com.example.assign_library.service;

import com.example.assign_library.entity.Loan;
import com.example.assign_library.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {
    @Autowired private LoanRepository repo;

    public List<Loan> findAll() { return repo.findAll(); }

    // Logic for Global History (Sorted)
    public List<Loan> findAllHistory() {
        return repo.findAll(Sort.by(Sort.Direction.DESC, "loanDate"));
    }

    // Logic for Specific Member History
    public List<Loan> findHistoryByMember(Long memberId) {
        return repo.findByMemberIdOrderByLoanDateDesc(memberId);
    }

    public void borrowBook(Loan loan) {
        loan.setLoanDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(14));
        loan.setReturned(false);
        repo.save(loan);
    }

    public void returnBook(Long id) {
        Loan loan = repo.findById(id).orElseThrow(() -> new RuntimeException("Loan not found"));
        loan.setReturnDate(LocalDate.now());
        loan.setReturned(true);
        repo.save(loan);
    }
}