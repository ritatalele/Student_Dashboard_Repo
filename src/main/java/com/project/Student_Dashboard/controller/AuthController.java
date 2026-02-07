package com.project.Student_Dashboard.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.Student_Dashboard.auth.dto.LoginRequestDto;
import com.project.Student_Dashboard.auth.dto.RegisterRequestDto;
import com.project.Student_Dashboard.auth.service.AuthUserService;
import com.project.Student_Dashboard.model.LoginHistory;
import com.project.Student_Dashboard.repo.LoginHistoryRepo;

@RestController
@RequestMapping("/auth") //tells spring that this class will handle web pages request(urls)
public class AuthController {
	
	@Autowired
	LoginHistoryRepo historyRepo;
	
	AuthUserService authUserService;

	 @PostMapping("/login")
	    public ResponseEntity<?> login(@RequestBody LoginRequestDto dto) {
	        return authUserService.login(dto);
	    }

	    @PostMapping("/register")
	    public ResponseEntity<?> register(@RequestBody RegisterRequestDto dto) {
	        return authUserService.register(dto);
	    }
	
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
