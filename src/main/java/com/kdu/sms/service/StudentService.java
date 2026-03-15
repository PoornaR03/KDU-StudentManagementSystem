package com.kdu.sms.service;

import com.kdu.sms.audit.AuditService;
import com.kdu.sms.model.Course;
import com.kdu.sms.model.CourseHistory;
import com.kdu.sms.model.Student;
import com.kdu.sms.repository.CourseHistoryRepository;
import com.kdu.sms.repository.CourseRepository;
import com.kdu.sms.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final CourseHistoryRepository courseHistoryRepository;
    private final AuditService auditService;

    // ─── Generate Unique Student Number ─────────────────────────────────────────
    public String generateStudentNumber() {
        String year = String.valueOf(Year.now().getValue());
        Integer maxSeq = studentRepository.findMaxSequenceForYear(year);
        int nextSeq = (maxSeq == null ? 0 : maxSeq) + 1;
        return String.format("KDU-%s-%04d", year, nextSeq);
    }

    // ─── Add Student ─────────────────────────────────────────────────────────────
    public Student addStudent(Student student) {
        // Validate duplicates
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + student.getEmail());
        }
        if (studentRepository.existsByNic(student.getNic())) {
            throw new IllegalArgumentException("NIC already registered: " + student.getNic());
        }

        student.setStudentNumber(generateStudentNumber());
        student.setEnrolledDate(LocalDate.now());

        Student saved = studentRepository.save(student);

        // If a course is assigned, record history
        if (saved.getCurrentCourse() != null) {
            recordCourseHistory(saved, saved.getCurrentCourse(), CourseHistory.HistoryStatus.ENROLLED, "Initial enrollment");
        }

        auditService.log("STUDENT", saved.getId(), "CREATE",
                "Student created: " + saved.getFullName() + " [" + saved.getStudentNumber() + "]");
        return saved;
    }

    // ─── Update Student ───────────────────────────────────────────────────────────
    public Student updateStudent(Long id, Student updated) {
        Student existing = getStudentById(id);
        String oldInfo = existing.getFullName() + " | " + existing.getEmail();

        // Check if course changed
        boolean courseChanged = false;
        Course oldCourse = existing.getCurrentCourse();
        Course newCourse = updated.getCurrentCourse();

        if (newCourse != null && (oldCourse == null || !oldCourse.getId().equals(newCourse.getId()))) {
            courseChanged = true;
        }

        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());
        existing.setNic(updated.getNic());
        existing.setPhone(updated.getPhone());
        existing.setAddress(updated.getAddress());
        existing.setDateOfBirth(updated.getDateOfBirth());
        existing.setGender(updated.getGender());
        existing.setStatus(updated.getStatus());
        existing.setCurrentCourse(newCourse);

        Student saved = studentRepository.save(existing);

        // Record course history if changed
        if (courseChanged) {
            if (oldCourse != null) {
                recordCourseHistory(saved, oldCourse, CourseHistory.HistoryStatus.TRANSFERRED,
                        "Transferred from " + oldCourse.getCourseName());
            }
            recordCourseHistory(saved, newCourse, CourseHistory.HistoryStatus.ENROLLED,
                    "Enrolled in " + newCourse.getCourseName());
        }

        auditService.log("STUDENT", id, "UPDATE",
                "Student updated: " + saved.getFullName(), oldInfo, saved.getFullName() + " | " + saved.getEmail());
        return saved;
    }

    // ─── Remove Student ───────────────────────────────────────────────────────────
    public void removeStudent(Long id) {
        Student student = getStudentById(id);
        String info = student.getFullName() + " [" + student.getStudentNumber() + "]";
        studentRepository.deleteById(id);
        auditService.log("STUDENT", id, "DELETE", "Student deleted: " + info);
    }

    // ─── List Students ────────────────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Student> searchStudents(String query) {
        return studentRepository.searchStudents(query);
    }

    // ─── Get Student By ID ────────────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
    }

    @Transactional(readOnly = true)
    public Optional<Student> getStudentByNumber(String studentNumber) {
        return studentRepository.findByStudentNumber(studentNumber);
    }

    // ─── Course History ────────────────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<CourseHistory> getCourseHistory(Long studentId) {
        return courseHistoryRepository.findByStudentIdOrderByRecordedAtDesc(studentId);
    }

    private void recordCourseHistory(Student student, Course course,
                                      CourseHistory.HistoryStatus status, String remarks) {
        CourseHistory history = CourseHistory.builder()
                .student(student)
                .course(course)
                .enrolledDate(LocalDate.now())
                .status(status)
                .remarks(remarks)
                .build();
        courseHistoryRepository.save(history);
    }

    // ─── Stats ────────────────────────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public long countActive() {
        return studentRepository.countActiveStudents();
    }

    @Transactional(readOnly = true)
    public long countAll() {
        return studentRepository.count();
    }
}
