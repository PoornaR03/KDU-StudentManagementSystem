package com.kdu.sms.repository;

import com.kdu.sms.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentNumber(String studentNumber);

    Optional<Student> findByEmail(String email);

    Optional<Student> findByNic(String nic);

    List<Student> findByStatus(Student.StudentStatus status);

    List<Student> findByCurrentCourseId(Long courseId);

    @Query("SELECT s FROM Student s WHERE " +
           "LOWER(s.firstName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(s.lastName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(s.studentNumber) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(s.email) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(s.nic) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Student> searchStudents(@Param("query") String query);

    @Query("SELECT COUNT(s) FROM Student s WHERE s.status = 'ACTIVE'")
    long countActiveStudents();

    @Query("SELECT MAX(CAST(SUBSTRING(s.studentNumber, 10) AS int)) FROM Student s " +
           "WHERE s.studentNumber LIKE CONCAT('KDU-', :year, '-%')")
    Integer findMaxSequenceForYear(@Param("year") String year);

    boolean existsByStudentNumber(String studentNumber);
    boolean existsByEmail(String email);
    boolean existsByNic(String nic);
}
