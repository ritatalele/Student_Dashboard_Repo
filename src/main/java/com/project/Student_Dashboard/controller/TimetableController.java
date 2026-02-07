package com.project.Student_Dashboard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.project.Student_Dashboard.model.User;
import com.project.Student_Dashboard.service.TimetableService;

import org.springframework.ui.Model;

@Controller
@RequestMapping("/timetable")
public class TimetableController {

    @Autowired
    private TimetableService timetableService;

    @GetMapping("/me")
    public String viewTimetable(Model model, Authentication auth) {

        User user = (User) auth.getPrincipal();
        //model.addAttribute("timetable",
                //timetableService.getTimetableForClass(user.getClassSection()));

        return "timetable";
    }
}

