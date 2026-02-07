//added class on 26/1
package com.project.Student_Dashboard.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.model.Notice;
import com.project.Student_Dashboard.model.NoticeRead;
import com.project.Student_Dashboard.model.User;

public interface NoticeReadRepository extends JpaRepository<NoticeRead, Long> {

    // Check if a notice is already read by a user
    boolean existsByUserAndNotice(AuthUser user, Notice notice);
    boolean existsByNoticeAndUser(Notice notice, AuthUser user);
}
