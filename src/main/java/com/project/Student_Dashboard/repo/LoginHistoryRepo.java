package com.project.Student_Dashboard.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.Student_Dashboard.model.LoginHistory;

public interface LoginHistoryRepo extends JpaRepository<LoginHistory, Integer> {

    List<LoginHistory> findTop5ByRoleOrderByLoginTimeDesc(String role);

}
