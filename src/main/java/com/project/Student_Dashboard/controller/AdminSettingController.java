package com.project.Student_Dashboard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/admin")
public class AdminSettingController {

    @Autowired
    private AuthUserRepository authUserRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ================= setting page =================
    @GetMapping("/settings")
    public String settingsPage(Authentication auth, Model model) {

        String email = auth.getName();

        AuthUser admin = authUserRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        model.addAttribute("name", admin.getName());
        model.addAttribute("email", admin.getEmail());

        return "manage-settings";
    }

    // ================= Update Profile =================
    @PostMapping("/settings/profile")
    public String updateProfile(@RequestParam String name,
                                @RequestParam String email,
                                Authentication auth,
                                HttpServletRequest request,
                                RedirectAttributes ra) throws Exception {

        AuthUser admin = authUserRepo.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        boolean emailChanged = !admin.getEmail().equals(email);

        admin.setName(name);
        admin.setEmail(email);
        authUserRepo.save(admin);

        if (emailChanged) {
            request.logout(); //re-login required
            return "redirect:/login?profileUpdated";
        }

        ra.addFlashAttribute("success", "Profile updated successfully");
        return "redirect:/admin/settings";
    }

    //Why use PasswordEncoder.matches()?
    //Because passwords are stored in encrypted form, not plain text.
    // ================= Change Password =================
    @PostMapping("/settings/password")
    public String changePassword(@RequestParam String currentPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 Authentication auth,
                                 RedirectAttributes ra) {

        AuthUser admin = authUserRepo.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        //Compares raw password with hashed password
        if (!passwordEncoder.matches(currentPassword, admin.getPassword())) {
            ra.addFlashAttribute("error", "Current password is incorrect");
            return "redirect:/admin/settings";
        }

        if (!newPassword.equals(confirmPassword)) {
            ra.addFlashAttribute("error", "Passwords do not match");
            return "redirect:/admin/settings";
        }

        admin.setPassword(passwordEncoder.encode(newPassword));
        authUserRepo.save(admin);

        ra.addFlashAttribute("success", "Password changed successfully");
        return "redirect:/admin/settings";
    }
}
