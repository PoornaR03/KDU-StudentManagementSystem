package com.kdu.sms.service;

import com.kdu.sms.audit.AuditService;
import com.kdu.sms.model.Course;
import com.kdu.sms.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;
    private final AuditService auditService;

    public Course addCourse(Course course) {
        if (courseRepository.existsByCourseCode(course.getCourseCode())) {
            throw new IllegalArgumentException("Course code already exists: " + course.getCourseCode());
        }
        Course saved = courseRepository.save(course);
        auditService.log("COURSE", saved.getId(), "CREATE",
                "Course created: " + saved.getCourseCode() + " - " + saved.getCourseName());
        return saved;
    }

    public Course updateCourse(Long id, Course updated) {
        Course existing = getCourseById(id);
        String oldInfo = existing.getCourseCode() + " | " + existing.getCourseName();

        existing.setCourseCode(updated.getCourseCode());
        existing.setCourseName(updated.getCourseName());
        existing.setDescription(updated.getDescription());
        existing.setFaculty(updated.getFaculty());
        existing.setDepartment(updated.getDepartment());
        existing.setCredits(updated.getCredits());
        existing.setDurationYears(updated.getDurationYears());
        existing.setStatus(updated.getStatus());

        Course saved = courseRepository.save(existing);
        auditService.log("COURSE", id, "UPDATE",
                "Course updated: " + saved.getCourseCode(), oldInfo,
                saved.getCourseCode() + " | " + saved.getCourseName());
        return saved;
    }

    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        String info = course.getCourseCode() + " - " + course.getCourseName();
        courseRepository.deleteById(id);
        auditService.log("COURSE", id, "DELETE", "Course deleted: " + info);
    }

    @Transactional(readOnly = true)
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Course> getActiveCourses() {
        return courseRepository.findByStatus(Course.CourseStatus.ACTIVE);
    }

    @Transactional(readOnly = true)
    public List<Course> searchCourses(String query) {
        return courseRepository.searchCourses(query);
    }

    @Transactional(readOnly = true)
    public long countAll() {
        return courseRepository.count();
    }
}
