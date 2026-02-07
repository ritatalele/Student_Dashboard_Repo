package com.project.Student_Dashboard.service;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.User;
import com.project.Student_Dashboard.repo.UserRepository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private AuthUserRepository authUserRepo;  // students/faculty

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Optional<User> adminOpt = userRepo.findByEmail(username);
        if (adminOpt.isPresent()) {
            User admin = adminOpt.get();

            return org.springframework.security.core.userdetails.User
                    .withUsername(admin.getEmail())
                    .password(admin.getPassword())
                    .roles(admin.getRole().toString().toUpperCase()) // admin → ROLE_ADMIN
                    .build();
        }

        
        AuthUser user = authUserRepo.findByEmail(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole()) // STUDENT / FACULTY
                .build();
    }
    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email).orElse(null);
    }
    
    @Autowired
    private UserRepository userRepo;

    public User authenticate(String username, String password, String role) {

        User user = userRepo.findByEmail(username)
                .orElse(userRepo.findByRollNo(username).orElse(null));

        if (user == null) return null;

        if (!user.getPassword().equals(password)) return null;

        if (!user.getRole().toString().equalsIgnoreCase(role)) return null;

        return user;
    }

}

