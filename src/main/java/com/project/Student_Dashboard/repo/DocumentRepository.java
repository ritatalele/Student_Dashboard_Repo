package com.project.Student_Dashboard.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.model.Document;
import com.project.Student_Dashboard.model.User;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByUser(AuthUser user);
}
