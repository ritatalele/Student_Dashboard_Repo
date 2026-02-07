package com.project.Student_Dashboard.auth.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.project.Student_Dashboard.auth.dto.*;
import com.project.Student_Dashboard.auth.service.AuthUserService;
import com.project.Student_Dashboard.auth.service.EmailService;
import com.project.Student_Dashboard.model.User;
import com.project.Student_Dashboard.repo.UserRepository;
import com.project.Student_Dashboard.service.MyUserDetailsService;

@Controller("mainAuthController")
public class AuthController {

    @Autowired
    private AuthUserService authService;

//    @Autowired
//    private EmailService emailService;
    
    @Autowired 
    private MyUserDetailsService loginService;
    
    @Autowired
    private BCryptPasswordEncoder encoder;
    
//    @Autowired
//    private UserRepository userRepo;
    
    @PostMapping("/register")
    public String register(
            @ModelAttribute("registerDto") RegisterRequestDto dto,
            Model model) {

        ResponseEntity<?> response = authService.register(dto);

        if (!response.getStatusCode().is2xxSuccessful()) {
            ApiResponseDto apiResponse = (ApiResponseDto) response.getBody();
            model.addAttribute("error", apiResponse.getMessage());
            return "register";
        }

        Map<String, String> data = (Map<String, String>) response.getBody();

        model.addAttribute("success", true);

        model.addAttribute("regNo", data.get("regNo"));
        model.addAttribute("name", data.get("name"));
        model.addAttribute("email", data.get("email"));
        model.addAttribute("mobile", data.get("mobile"));

        model.addAttribute("registerDto", new RegisterRequestDto());

        return "register";
    }



}

