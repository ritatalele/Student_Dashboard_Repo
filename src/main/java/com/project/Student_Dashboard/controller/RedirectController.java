package com.project.Student_Dashboard.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.project.Student_Dashboard.model.User;

@Controller
public class RedirectController {

    @GetMapping("/redirect")
    public String redirectByRole(Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        switch (user.getRole()) {
            case admin:
                return "redirect:/admin/dashboard";
            case faculty:
                return "redirect:/faculty/dashboard";
            default:
                return "redirect:/dashboard";
        }
    }
}

