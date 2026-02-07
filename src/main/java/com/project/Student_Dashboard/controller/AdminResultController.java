package com.project.Student_Dashboard.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.Marks;
import com.project.Student_Dashboard.service.MarksService;

@Controller
@RequestMapping("/admin/results")
public class AdminResultController {

    @Autowired
    private AuthUserRepository authUserRepo;

    @Autowired
    private MarksService marksService;

    @GetMapping
    public String studentList(Model model) {

        List<AuthUser> students = authUserRepo.findByRole("STUDENT");

        model.addAttribute("students", students);

        return "admin-results-students";
    }

    //Student-wise results
    @GetMapping("/{registrationNumber}")
    public String studentResults(@PathVariable String registrationNumber,
                                 Model model) {

        AuthUser student = authUserRepo.findById(registrationNumber)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<Marks> results =
                marksService.getAllMarksByStudent(student);

        model.addAttribute("results", results);

        return "admin-student-results";
    }

}
