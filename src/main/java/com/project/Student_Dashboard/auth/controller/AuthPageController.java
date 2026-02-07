package com.project.Student_Dashboard.auth.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.project.Student_Dashboard.auth.dto.LoginRequestDto;
import com.project.Student_Dashboard.auth.dto.RegisterRequestDto;

@Controller
public class AuthPageController {

	@GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("loginDto", new LoginRequestDto());
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("registerDto", new RegisterRequestDto());
        return "register";
    }

}
