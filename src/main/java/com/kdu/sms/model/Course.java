package com.kdu.sms.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Course code is required")
    @Column(name = "course_code", unique = true, nullable = false, length = 20)
    private String courseCode;   // e.g. CS101

    @NotBlank(message = "Course name is required")
    @Column(name = "course_name", nullable = false, length = 200)
    private String courseName;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "faculty", length = 150)
    private String faculty;

    @Column(name = "department", length = 150)
    private String department;

    @Min(value = 1, message = "Credits must be at least 1")
    @Column(name = "credits")
    private Integer credits;

    @Min(value = 1, message = "Duration must be at least 1")
    @Column(name = "duration_years")
    private Integer durationYears;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    @Builder.Default
    private CourseStatus status = CourseStatus.ACTIVE;

    @Column(name = "created_at")
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "currentCourse", fetch = FetchType.LAZY)
    @Builder.Default
    private List<Student> enrolledStudents = new ArrayList<>();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public int getEnrolledCount() {
        return enrolledStudents != null ? enrolledStudents.size() : 0;
    }

    public enum CourseStatus {
        ACTIVE, INACTIVE, DISCONTINUED
    }
}
