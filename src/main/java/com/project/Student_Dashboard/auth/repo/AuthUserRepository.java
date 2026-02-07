package com.project.Student_Dashboard.auth.repo;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.Student_Dashboard.auth.entity.AuthUser;

public interface AuthUserRepository extends JpaRepository<AuthUser, String> {

    boolean existsByEmail(String email);
    boolean existsByMobile(String mobile);
    boolean existsByAadhaar(String aadhaar);

    Optional<AuthUser> findByEmail(String email);
    List<AuthUser> findByRole(String role);
    long countByRoleIgnoreCaseAndGenderIgnoreCase(String role, String gender);
    
    long countByRoleIgnoreCase(String role);
    
    Optional<AuthUser> findByRegistrationNumber(String registrationNumber);
    
    long countByRole(String role);
    
    void deleteByRegistrationNumber(String registrationNumber);
    
    List<AuthUser> findTop5ByRoleOrderByRegistrationNumberDesc(String role);




}
