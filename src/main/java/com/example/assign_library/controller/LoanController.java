package com.example.assign_library.controller;

import com.example.assign_library.entity.Loan;
import com.example.assign_library.service.BookService;
import com.example.assign_library.service.LoanService;
import com.example.assign_library.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
@Controller
@RequestMapping("/loans")
public class LoanController {
    @Autowired private LoanService loanService;
    @Autowired private BookService bookService;
    @Autowired private MemberService memberService;

    @GetMapping // Path: /loans
    public String list(Model model) {
        model.addAttribute("loans", loanService.findAll().stream().filter(l -> !l.isReturned()).toList());
        return "loans/list";
    }

    @GetMapping("/history") // Path: /loans/history
    public String globalHistory(Model model) {
        model.addAttribute("history", loanService.findAllHistory());
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("isGlobal", true);
        return "loans/history";
    }

    @GetMapping("/member/{id}") // Path: /loans/member/{id}
    public String memberHistory(@PathVariable Long id, Model model) {
        model.addAttribute("member", memberService.findById(id));
        model.addAttribute("history", loanService.findHistoryByMember(id));
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("isGlobal", false);
        return "loans/history";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Loan loan) {
        loanService.borrowBook(loan);
        return "redirect:/loans";
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    @PostMapping("/return/{id}") // Must be PostMapping if the HTML is method="post"
    public String returnBook(@PathVariable Long id) {
        loanService.returnBook(id);
        return "redirect:/loans";
    }

    // This makes the URL: localhost:8080/loans/new
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("loan", new Loan());
        model.addAttribute("books", bookService.findAvailableBooks());
        model.addAttribute("members", memberService.findAll());
        return "loans/form"; // Points to src/main/resources/templates/loans/form.html
    }
}