package com.project.Student_Dashboard.auth.service;

import org.springframework.http.ResponseEntity;
import com.project.Student_Dashboard.auth.dto.LoginRequestDto;
import com.project.Student_Dashboard.auth.dto.RegisterRequestDto;

public interface AuthUserService {

    ResponseEntity<?> register(RegisterRequestDto dto);
    ResponseEntity<?> login(LoginRequestDto dto);
}
