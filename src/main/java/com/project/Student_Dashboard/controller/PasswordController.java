package com.project.Student_Dashboard.controller;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.auth.service.EmailService;

@Controller
public class PasswordController {

    @Autowired
    private AuthUserRepository authUserRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/forgot-password")
    public String forgotPasswordPage() {
        return "forgot-password";
    }

    @GetMapping("/verify-otp")
    public String verifyOtpPage(@RequestParam String email, Model model) {
        model.addAttribute("email", email);
        return "verify-otp";
    }

    @GetMapping("/reset-password")
    public String resetPasswordPage(@RequestParam String email, Model model) {
        model.addAttribute("email", email);
        return "reset-password";
    }

    @PostMapping("/forgot-password")
    public String processForgotPassword(@RequestParam String email, Model model) {

        AuthUser user = authUserRepository.findByEmail(email).orElse(null);

        if (user == null) {
            model.addAttribute("message", "User not found!");
            return "forgot-password";
        }

        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        user.setResetOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(1));
        user.setOtpAttempts(0);
        user.setOtpLockTime(null);

        authUserRepository.save(user);
        emailService.sendEmail(
        	    email,
        	    "Password Reset OTP",
        	    "Your OTP is: " + otp + "\nValid for 1 minute."
        	);


        model.addAttribute("email", email);
        model.addAttribute("message", "OTP sent to your email.");
        return "verify-otp";
    }

    @PostMapping("/resend-otp")
    public String resendOtp(@RequestParam String email, Model model) {

        AuthUser user = authUserRepository.findByEmail(email).orElse(null);

        if (user == null) {
            model.addAttribute("message", "User not found!");
            return "forgot-password";
        }

        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        user.setResetOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(1));
        user.setOtpAttempts(0);
        user.setOtpLockTime(null);

        authUserRepository.save(user);
        emailService.sendEmail(
        	    email,
        	    "Password Reset OTP",
        	    "Your OTP is: " + otp + "\nValid for 1 minute."
        	);


        model.addAttribute("email", email);
        model.addAttribute("message", "New OTP sent.");
        return "verify-otp";
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String email,
                            @RequestParam String otp,
                            Model model) {

        AuthUser user = authUserRepository.findByEmail(email).orElse(null);

        if (user == null) {
            model.addAttribute("message", "User not found!");
            return "forgot-password";
        }

        if (user.getOtpLockTime() != null &&
            user.getOtpLockTime().isAfter(LocalDateTime.now())) {

            model.addAttribute("message", "Account locked. Try again later.");
            model.addAttribute("email", email);
            return "verify-otp";
        }

        if (user.getOtpExpiry() == null ||
            user.getOtpExpiry().isBefore(LocalDateTime.now())) {

            model.addAttribute("message", "OTP expired.");
            return "forgot-password";
        }

        if (!otp.equals(user.getResetOtp())) {

            user.setOtpAttempts(user.getOtpAttempts() + 1);

            if (user.getOtpAttempts() >= 3) {
                user.setOtpLockTime(LocalDateTime.now().plusMinutes(5));
                user.setOtpAttempts(0);
            }

            authUserRepository.save(user);

            model.addAttribute("message", "Invalid OTP.");
            model.addAttribute("email", email);
            return "verify-otp";
        }

        user.setOtpAttempts(0);
        user.setOtpLockTime(null);
        authUserRepository.save(user);

        model.addAttribute("email", email);
        return "reset-password";
    }

    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String email,
                                @RequestParam String newPassword,
                                @RequestParam String confirmPassword,
                                Model model) {

        AuthUser user = authUserRepository.findByEmail(email).orElse(null);

        if (user == null) {
            model.addAttribute("message", "User not found.");
            return "forgot-password";
        }

        if (!newPassword.equals(confirmPassword)) {
            model.addAttribute("message", "Passwords do not match.");
            model.addAttribute("email", email);
            return "reset-password";
        }

        if (passwordEncoder.matches(newPassword, user.getPassword())) {
            model.addAttribute("message", "New password cannot be same as old.");
            model.addAttribute("email", email);
            return "reset-password";
        }

        user.setPassword(passwordEncoder.encode(newPassword));

        user.setResetOtp(null);
        user.setOtpExpiry(null);
        user.setOtpAttempts(0);
        user.setOtpLockTime(null);

        authUserRepository.save(user);

        model.addAttribute("message", "Password reset successful.");
        return "login";
    }
}
