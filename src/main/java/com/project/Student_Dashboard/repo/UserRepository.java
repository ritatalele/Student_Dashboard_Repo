package com.project.Student_Dashboard.repo;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.Student_Dashboard.model.User;
import com.project.Student_Dashboard.model.User.Role;

public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findByRollNo(String rollNo);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    List<User> findByRole(Role role);
}
