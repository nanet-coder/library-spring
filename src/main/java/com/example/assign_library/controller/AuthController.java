package com.example.assign_library.controller;

import com.example.assign_library.dto.UserDto;
import com.example.assign_library.entity.User;
import com.example.assign_library.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") UserDto userDto) {
        // Check if fields are empty
        if(userDto.getEmail() == null || userDto.getEmail().isEmpty()) {
            return "redirect:/register?error";
        }

        userService.save(userDto);
        return "redirect:/login?success";
    }


}