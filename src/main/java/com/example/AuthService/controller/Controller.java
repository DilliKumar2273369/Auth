package com.example.AuthService.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/auth")
public class Controller {
    
    @GetMapping("/")
    public String redirectToHome() {
        return "redirect:/index.html";
    }

    @GetMapping("/login")
    public String redirectToLogin() {
        return "redirect:/login.html";
    }

    @GetMapping("/signup")
    public String redirectToSignup() {
        return "redirect:/signup.html";
    }




}
