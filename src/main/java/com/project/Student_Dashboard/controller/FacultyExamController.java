package com.project.Student_Dashboard.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.Exam;
import com.project.Student_Dashboard.model.Notification;
import com.project.Student_Dashboard.repo.ExamRepository;
import com.project.Student_Dashboard.repo.NotificationRepository;

@Controller
@RequestMapping("/faculty/exams")
public class FacultyExamController {

    @Autowired
    private ExamRepository examRepo;

    @Autowired
    private NotificationRepository notificationRepo;

    @Autowired
    private AuthUserRepository authUserRepo;

    @GetMapping("/add")
    public String addExamForm(Model model) {
        model.addAttribute("exam", new Exam());
        return "faculty-create-exam";
    }

    @PostMapping("/save")
    public String saveExam(@ModelAttribute Exam exam,
                           Authentication authentication) {

        //get logged-in email
        String email = authentication.getName();

        //fetch FACULTY from auth_users
        AuthUser faculty = authUserRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        if (!"FACULTY".equals(faculty.getRole())) {
            throw new RuntimeException("Access denied");
        }

        //save exam
        exam.setCreatedBy(faculty);
        exam.setActive(false); // admin approval required
        examRepo.save(exam);

        //send notification to ADMIN
        Notification n = new Notification();
        n.setReceiverRole("ADMIN");
        n.setSenderRole("FACULTY");
        n.setSenderName(faculty.getName());
        n.setMessage("New exam created: " + exam.getExamName());
        n.setRead(false);
        n.setCreatedAt(LocalDateTime.now());

        notificationRepo.save(n);

        return "redirect:/faculty/dashboard";
    }
}
