package com.example.assign_library.controller;

import com.example.assign_library.entity.Member;
import com.example.assign_library.entity.Loan;
import com.example.assign_library.service.MemberService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("members", service.findAll());
        return "members/list";
    }

    // NEW: View Member Profile and Loan History
    @GetMapping("/history/{id}")
    public String viewHistory(@PathVariable Long id, Model model) {
        Member member = service.findById(id);
        // This method was added to your MemberService in the previous step
        List<Loan> history = service.getMemberLoanHistory(id);

        model.addAttribute("member", member);
        model.addAttribute("history", history);
        return "members/history";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("member", new Member());
        return "members/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("member", service.findById(id));
        return "members/form";
    }

    @PostMapping("/save")
    public String saveMember(@ModelAttribute("member") Member member, RedirectAttributes ra) {
        try {
            service.save(member);
            ra.addFlashAttribute("message", "Member saved successfully!");
            return "redirect:/members";
        } catch (RuntimeException e) {
            // If the email is a duplicate, send the error message back to the form
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/members/new";
        }
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    @GetMapping("/delete/{id}")
    public String deleteMember(@PathVariable Long id, RedirectAttributes ra) {
        try {
            service.deleteById(id);
            ra.addFlashAttribute("success", "Member deleted successfully.");
        } catch (Exception e) {
            // This catches the database error and sends a message instead of a crash
            ra.addFlashAttribute("error", "Cannot delete member: They have active loans or history!");
        }
        return "redirect:/members";
    }
}