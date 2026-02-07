package com.project.Student_Dashboard.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.Notice;
import com.project.Student_Dashboard.repo.NoticeReadRepository;
import com.project.Student_Dashboard.service.NoticeService;

import org.springframework.ui.Model;

@Controller
@RequestMapping("/notices")
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    @Autowired
    private AuthUserRepository authUserRepo;
    
    @Autowired
    private NoticeReadRepository noticeReadRepo;
    
    @GetMapping
    public String viewNotices(Model model) {
        model.addAttribute("notices", noticeService.getAllNotices());
        return "notices";
    }
    
    
    @GetMapping("/admin/addNotice")
    public String addNoticeForm(Model model) {

        model.addAttribute("notice", new Notice());

        return "add-notice";
    }

    @PostMapping("/admin/saveNotice")
    public String saveNotice(@ModelAttribute Notice notice) {

        noticeService.saveNotice(notice);

        return "redirect:/admin/dashboard";
    }

    @GetMapping("/student/notices")
    public String studentNotices(Model model, Authentication auth) {

        AuthUser user = authUserRepo
                .findByEmail(auth.getName())
                .orElseThrow();

        List<Notice> notices = noticeService.getAllNotices();

        for (Notice notice : notices) {
            noticeService.markAsRead(notice, user);
        }

        model.addAttribute("notices", notices);
        return "student-notices";
    }
}

