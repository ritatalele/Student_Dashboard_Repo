package com.project.Student_Dashboard.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.model.CalendarEvent;
import com.project.Student_Dashboard.model.Notice;
import com.project.Student_Dashboard.model.NoticeRead;
import com.project.Student_Dashboard.repo.CalendarEventRepository;
import com.project.Student_Dashboard.repo.NoticeReadRepository;
import com.project.Student_Dashboard.repo.NoticeRepository;

@Service
public class NoticeService {

    @Autowired
    private NoticeRepository noticeRepo;
    
    @Autowired
    private CalendarEventRepository calendarRepo;
    
    @Autowired
    private NoticeReadRepository noticeReadRepository;

    public List<Notice> getAllNotices() {
        return noticeRepo.findAll();
    }
 //ADD THIS METHOD HERE
    public void markAsRead(Notice notice, AuthUser user) {

        //Prevent duplicate rows
        if (noticeReadRepository.existsByNoticeAndUser(notice, user)) {
            return;
        }

        //Ensure notice is managed (has ID)
        Notice managedNotice = noticeRepo.findById(notice.getNoticeId())
                .orElseThrow(() -> new RuntimeException("Notice not found"));

        Notice savedNotice = noticeRepo.save(notice); // ID generated

        NoticeRead nr = new NoticeRead();
        nr.setNotice(savedNotice);
        nr.setUser(user);
        nr.setReadAt(LocalDateTime.now());

        noticeReadRepository.save(nr);
        
        CalendarEvent event = new CalendarEvent();
        event.setTitle(notice.getTitle());
        event.setType("NOTICE");
        event.setEventDate(
            notice.getCreatedAt().toLocalDate()
        );

        calendarRepo.save(event);

    }

    public void saveNotice(Notice notice) {
        notice.setCategory("GENERAL"); // or ACADEMIC / EXAM / EVENT
        noticeRepo.save(notice);
    }

    public void deleteNotice(Long id) {
    	noticeRepo.deleteById(id);
    }
    public List<Notice> searchByTitle(String keyword) {
        return noticeRepo.findByTitleContaining(keyword);
    }
    public List<Notice> getLatestNotices() {
        return noticeRepo.findTop5ByOrderByCreatedAtDesc();
    }

    public List<Notice> findByDate(String date) {
        return noticeRepo.findByCreatedAtContaining(date);
    }
    public Notice getNoticeById(Long id) {
        return noticeRepo.findById(id).orElse(null);
    }
    public List<Notice> getActiveNotices() {
        return noticeRepo.findTop5ByOrderByCreatedAtDesc();
    }




}

