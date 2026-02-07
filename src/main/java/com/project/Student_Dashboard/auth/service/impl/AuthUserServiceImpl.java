package com.project.Student_Dashboard.auth.service.impl;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.Student_Dashboard.auth.dto.*;
import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.auth.service.AuthUserService;
import com.project.Student_Dashboard.auth.service.EmailService;
import com.project.Student_Dashboard.auth.util.JwtUtil;

@Service
public class AuthUserServiceImpl implements AuthUserService {

    @Autowired
    private AuthUserRepository repo;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Autowired
    private EmailService emailService;

    @Override
    public ResponseEntity<?> register(RegisterRequestDto dto) {

        if (repo.existsByEmail(dto.getEmail()))
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiResponseDto("Email already exists", false));

        if (repo.existsByMobile(dto.getMobile()))
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiResponseDto("Mobile already exists", false));

        if (repo.existsByAadhaar(dto.getAadhaar()))
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiResponseDto("Aadhaar already exists", false));

        String prefix = switch (dto.getRole()) {
            case "ADMIN" -> "ADM";
            case "FACULTY" -> "FAC";
            default -> "STD";
        };

        String regNo = prefix + LocalDate.now().getYear()
                + LocalDate.now().getMonthValue()
                + "434"
                + String.format("%04d", repo.count() + 1);

        AuthUser u = new AuthUser();
        u.setRegistrationNumber(regNo);
        u.setName(dto.getName());
        u.setEmail(dto.getEmail());
        u.setMobile(dto.getMobile());
        u.setAadhaar(dto.getAadhaar());
        u.setDob(dto.getDob());
        int age = Period.between(dto.getDob(), LocalDate.now()).getYears();
        u.setAge(age);

        u.setRole(dto.getRole());
        u.setCountry(dto.getCountry());
        u.setState(dto.getState());
        u.setCity(dto.getCity());
        u.setPincode(dto.getPincode());

        u.setPassword(encoder.encode(dto.getPassword()));

        repo.save(u);
        emailService.sendEmail(
        	    u.getEmail(),
        	    "Registration Successful 🎉",
        	    """
        	    Dear %s,

        	    Your registration was successful!

        	    Registration Number: %s
        	    Role: %s

        	    You can login here:
        	    http://localhost:7071/login

        	    Regards,
        	    Student Dashboard Team
        	    """.formatted(
        	        u.getName(),
        	        regNo,
        	        u.getRole()
        	    )
        	);


        Map<String, String> data = new HashMap<>();
        data.put("registrationNumber", regNo);
        data.put("email", u.getEmail());
        data.put("mobile", u.getMobile());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponseDto("Registered Successfully", true, data));

    }

    @Override
    public ResponseEntity<?> login(LoginRequestDto dto) {

        AuthUser u = repo.findByEmail(dto.getUsername())
                .orElse(repo.findById(dto.getUsername()).orElse(null));

        if (u == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponseDto("User not found", false));

        if (!encoder.matches(dto.getPassword(), u.getPassword()))
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ApiResponseDto("Invalid credentials", false));

        if (!u.getRole().equalsIgnoreCase(dto.getRole()))
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ApiResponseDto("Invalid role", false));

        return ResponseEntity.ok(
                new ApiResponseDto("Login successful", true,
                        JwtUtil.generateToken(u.getEmail(), u.getRole()))
        );
    }
}
