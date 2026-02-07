package com.project.Student_Dashboard.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.model.Exam;
import com.project.Student_Dashboard.model.User;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {

    long countByCreatedBy(AuthUser faculty);

    List<Exam> findByCreatedBy(AuthUser faculty);

    List<Exam> findByActiveTrue();

    // Exams already attempted by student
    @Query("""
        select ea.exam
        from ExamAttempt ea
        where ea.student = :student
    """)
    List<Exam> findAttemptedExams(AuthUser student);

    // Available exams (active but not attempted)
    @Query("""
        select e from Exam e
        where e.active = true
        and e not in (
            select ea.exam
            from ExamAttempt ea
            where ea.student = :student
        )
    """)
    List<Exam> findAvailableExams(AuthUser student);
}



/* <Exam,Long>
Exam - which entity this repository controls
Long - data type of primary key
Repository - connects to database without writing SQL quesries
automatically generates SQL for - insert,update,delete,select

What methods you get automatically
save(exam)
findById(id)
findAll()
deleteById(id)
count()

Without repository, you would have to write JDBC code
Connection con = DriverManager.getConnection(...);
PreparedStatement ps = con.prepareStatement("select * from exam");
ResultSet rs = ps.executeQuery();
*/