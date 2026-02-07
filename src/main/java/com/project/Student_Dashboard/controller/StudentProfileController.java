package com.project.Student_Dashboard.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;

@Controller
@RequestMapping("/student/profile")
public class StudentProfileController {

    @Autowired
    private AuthUserRepository authUserRepo;

    @GetMapping
    public String profile(Model model, Authentication authentication) {

        //Logged-in email (from Spring Security)
        String email = authentication.getName();

        //Fetch from auth_users table
        AuthUser student = authUserRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        model.addAttribute("student", student);

        return "student-profile";
    }
    @PostMapping("/upload-photo")
    public String uploadProfilePhoto(
            @RequestParam("photo") MultipartFile file,
            Authentication authentication) throws IOException {

        if (file.isEmpty()) {
            return "redirect:/student/profile";
        }

        String email = authentication.getName();

        AuthUser student = authUserRepo.findByEmail(email)
                .orElseThrow();

        // Folder path
        String uploadDir = "uploads/profile-pics/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        // Unique filename
        String fileName = student.getRegistrationNumber()
                + "_" + file.getOriginalFilename();

        Path filePath = Paths.get(uploadDir + fileName);
        Files.write(filePath, file.getBytes());

        // Save filename in DB
        student.setProfileImage(fileName);
        authUserRepo.save(student);

        return "redirect:/student/profile";
    }

}
