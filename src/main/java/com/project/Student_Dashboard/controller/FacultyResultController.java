package com.project.Student_Dashboard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.project.Student_Dashboard.service.MarksService;

@Controller
@RequestMapping("/faculty/results")
public class FacultyResultController {

    @Autowired
    private MarksService marksService;

    // View unpublished results
    @GetMapping
    public String viewResults(Model model) {

        model.addAttribute("results", marksService.getUnpublishedMarks());

        return "faculty-results";
    }

    // Publish result
    @PostMapping("/publish/{id}")
    public String publishResult(@PathVariable Long id) {

        marksService.publishMarks(id);

        return "redirect:/faculty/results";
    }
}
