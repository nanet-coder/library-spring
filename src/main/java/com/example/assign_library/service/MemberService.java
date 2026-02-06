package com.example.assign_library.service;

import com.example.assign_library.entity.Member;
import com.example.assign_library.entity.Loan;
import com.example.assign_library.repository.MemberRepository;
import com.example.assign_library.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MemberService {

    private final MemberRepository repo;

    @Autowired
    private LoanRepository loanRepo;

    // Line 19: The constructor name MUST match "MemberService"
    public MemberService(MemberRepository repo) {
        this.repo = repo;
    }

    public List<Member> findAll() {
        return repo.findAll();
    }

    public void save(Member member) {
        // Check if a member with this email already exists
        // (Assuming you have findByEmail in your MemberRepository)
        Optional<Member> existing = repo.findByEmail(member.getEmail());

        if (existing.isPresent() && !existing.get().getId().equals(member.getId())) {
            throw new RuntimeException("This email is already registered to another member!");
        }

        repo.save(member);
    }

    public Member findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Member not found"));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    // This allows the history view to work
    public List<Loan> getMemberLoanHistory(Long memberId) {
        return loanRepo.findByMemberIdOrderByLoanDateDesc(memberId);
    }

    public void deleteById(Long id) {
        // This MUST be here to actually trigger the SQL DELETE command
        repo.deleteById(id);
    }

}