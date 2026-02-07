package com.project.Student_Dashboard.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    //ADD THIS METHOD
    public void sendOtpEmail(String toEmail, String otp) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject("Password Reset OTP");
        message.setText(
            "Your OTP for password reset is: " + otp +
            "\n\nThis OTP is valid for 1 minute." +
            "\n\nIf you did not request this, please ignore."
        );

        mailSender.send(message);
    }
}
