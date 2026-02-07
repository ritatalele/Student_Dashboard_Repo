package com.project.Student_Dashboard.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.model.Marks;

public interface MarksRepository extends JpaRepository<Marks, Long> {

    //Admin + Faculty view (all attempts)
    List<Marks> findByStudent(AuthUser student);

    //Student dashboard (only published)
    List<Marks> findByStudentAndPublishedTrue(AuthUser student);
    
 // Faculty/Admin view (ALL marks)
    List<Marks> findByPublishedFalse();
    
    void deleteByStudent(AuthUser student);
}
