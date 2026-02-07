package com.project.Student_Dashboard.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.model.Notice;

public interface NoticeRepository extends JpaRepository<Notice, Long> { 
	List<Notice> findTop5ByOrderByCreatedAtDesc(); 
	List<Notice> findByTitleContaining(String title);

	List<Notice> findByCreatedAtContaining(String date);
	
	@Query("""
		    SELECT n FROM Notice n
		    WHERE n.expiryDate IS NULL
		       OR n.expiryDate >= :today	
		    ORDER BY n.createdAt DESC
		""")
		List<Notice> findActiveNotices(@Param("today") LocalDate today);

	//boolean existsByUserAndNotice(AuthUser user, Notice notice);


}
