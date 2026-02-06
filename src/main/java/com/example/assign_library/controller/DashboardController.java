package com.example.assign_library.controller;

import com.example.assign_library.entity.Loan;
import com.example.assign_library.service.BookService;
import com.example.assign_library.service.LoanService;
import com.example.assign_library.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    @Autowired private BookService bookService;
    @Autowired private MemberService memberService;
    @Autowired private LoanService loanService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        if (auth != null) {
            // DEBUGGING: Check terminal to see if you are LIBRARIAN or USER
            System.out.println("Current User: " + auth.getName());
            System.out.println("Current Authorities: " + auth.getAuthorities());

            model.addAttribute("username", auth.getName());
            model.addAttribute("role", auth.getAuthorities().iterator().next().getAuthority().replace("ROLE_", ""));
        }

        model.addAttribute("totalBooks", bookService.findAll().size());
        model.addAttribute("totalMembers", memberService.findAll().size());
        model.addAttribute("activeLoans", loanService.findAll().stream().filter(l -> !l.isReturned()).count());

        // Show only 5 items on dashboard
        model.addAttribute("recentLoans", loanService.findAllHistory().stream().limit(5).toList());
        return "dashboard";
    }
}