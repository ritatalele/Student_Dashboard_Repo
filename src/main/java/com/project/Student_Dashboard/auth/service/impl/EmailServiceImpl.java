package com.project.Student_Dashboard.auth.service.impl;

import com.project.Student_Dashboard.auth.service.EmailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Async("emailTaskExecutor")
    @Override
    public void sendEmail(String to, String subject, String message) {

        try {
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(to);
            mail.setSubject(subject);
            mail.setText(message);

            mailSender.send(mail);
        } catch (Exception ex) {
            System.err.println("Email sending failed: " + ex.getMessage());
        }
    }
    
    public void sendOtpEmail(String email, String otp) {

        String subject = "Password Reset OTP";
        String body =
                "Your OTP for password reset is: " + otp +
                "\n\nOTP is valid for 1 minute." +
                "\n\nIf you did not request this, please ignore.";

        sendEmail(email, subject, body);
    }
    
}
