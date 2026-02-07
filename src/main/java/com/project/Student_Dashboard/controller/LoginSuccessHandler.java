package com.project.Student_Dashboard.controller;

import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.LoginHistory;
import com.project.Student_Dashboard.repo.LoginHistoryRepo;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LoginSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private LoginHistoryRepo loginRepo;

    @Autowired
    private AuthUserRepository authUserRepo;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication)
            throws IOException, ServletException {

        String email = authentication.getName();

        //fetch users from auth_users
        AuthUser user = authUserRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        //save login history
        LoginHistory history = new LoginHistory();
        history.setRollNo(user.getRegistrationNumber());
        history.setName(user.getName());
        history.setRole(user.getRole());
        history.setLoginTime(LocalDateTime.now());

        loginRepo.save(history);

        switch (user.getRole()) {
            case "ADMIN":
                response.sendRedirect("/admin/dashboard");
                break;
            case "FACULTY":
                response.sendRedirect("/faculty/dashboard");
                break;
            default:
                response.sendRedirect("/student/dashboard");
        }
    }
}
