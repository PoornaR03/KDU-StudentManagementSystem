package com.kdu.sms.repository;

import com.kdu.sms.model.CourseHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseHistoryRepository extends JpaRepository<CourseHistory, Long> {

    List<CourseHistory> findByStudentIdOrderByRecordedAtDesc(Long studentId);

    List<CourseHistory> findByCourseIdOrderByRecordedAtDesc(Long courseId);
}
