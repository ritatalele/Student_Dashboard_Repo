package com.project.Student_Dashboard.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.core.Authentication;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.Document;
import com.project.Student_Dashboard.model.User;
import com.project.Student_Dashboard.service.DocumentService;

@Controller
@RequestMapping("/student/documents")
public class StudentDocumentController {

    @Autowired
    private DocumentService documentService;

    @Autowired
    private AuthUserRepository authUserRepo;

    // SHOW DOCUMENT PAGE + LIST
    @GetMapping
    public String documents(Model model, Authentication authentication) {

        //Get logged-in username (email)
        String email = authentication.getName();

        //Fetch AuthUser from DB
        AuthUser user = authUserRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        //Fetch documents
        List<Document> documents = documentService.getDocumentsByUser(user);

        model.addAttribute("documents", documents);

        return "student-documents";
    }

    @PostMapping("/upload")
    public String uploadDocument(@RequestParam("file") MultipartFile file,
                                 Authentication authentication) throws Exception {

        String email = authentication.getName();

        AuthUser user = authUserRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        documentService.upload(file, user);

        return "redirect:/student/documents";
    }
}
