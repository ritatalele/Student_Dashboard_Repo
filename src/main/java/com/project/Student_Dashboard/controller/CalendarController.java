package com.project.Student_Dashboard.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.project.Student_Dashboard.model.CalendarEvent;
import com.project.Student_Dashboard.repo.CalendarEventRepository;

@Controller
@RequestMapping("/calendar")
public class CalendarController {

    @Autowired
    private CalendarEventRepository calendarRepo;

    @GetMapping("/events")
    @ResponseBody
    public List<CalendarEvent> getAllEvents() {
        return calendarRepo.findAll();
    }
}

