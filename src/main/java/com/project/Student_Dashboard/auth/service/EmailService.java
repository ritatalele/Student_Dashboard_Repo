package com.project.Student_Dashboard.auth.service;

public interface EmailService {

    void sendEmail(String to, String subject, String message);
    
}