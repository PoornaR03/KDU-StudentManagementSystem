package com.kdu.sms.repository;

import com.kdu.sms.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    Optional<Course> findByCourseCode(String courseCode);

    List<Course> findByStatus(Course.CourseStatus status);

    @Query("SELECT c FROM Course c WHERE " +
           "LOWER(c.courseCode) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(c.courseName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(c.faculty) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Course> searchCourses(@Param("query") String query);

    boolean existsByCourseCode(String courseCode);
}
