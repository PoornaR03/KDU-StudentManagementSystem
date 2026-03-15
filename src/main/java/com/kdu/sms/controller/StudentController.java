package com.kdu.sms.controller;

import com.kdu.sms.model.Student;
import com.kdu.sms.service.CourseService;
import com.kdu.sms.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    // ─── List All Students ────────────────────────────────────────────────────────
    @GetMapping
    public String listStudents(@RequestParam(required = false) String search, Model model) {
        if (search != null && !search.isBlank()) {
            model.addAttribute("students", studentService.searchStudents(search));
            model.addAttribute("search", search);
        } else {
            model.addAttribute("students", studentService.getAllStudents());
        }
        return "students/list";
    }

    // ─── View Student Details ─────────────────────────────────────────────────────
    @GetMapping("/{id}")
    public String viewStudent(@PathVariable Long id, Model model) {
        Student student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        model.addAttribute("courseHistory", studentService.getCourseHistory(id));
        return "students/detail";
    }

    // ─── Add Student Form ─────────────────────────────────────────────────────────
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("courses", courseService.getActiveCourses());
        model.addAttribute("genders", Student.Gender.values());
        model.addAttribute("statuses", Student.StudentStatus.values());
        return "students/form";
    }

    // ─── Add Student Submit ───────────────────────────────────────────────────────
    @PostMapping("/add")
    public String addStudent(@Valid @ModelAttribute Student student,
                             BindingResult result,
                             @RequestParam(required = false) Long courseId,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("courses", courseService.getActiveCourses());
            model.addAttribute("genders", Student.Gender.values());
            model.addAttribute("statuses", Student.StudentStatus.values());
            return "students/form";
        }

        try {
            if (courseId != null) {
                student.setCurrentCourse(courseService.getCourseById(courseId));
            }
            Student saved = studentService.addStudent(student);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Student added successfully! Student Number: " + saved.getStudentNumber());
            return "redirect:/students/" + saved.getId();
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("courses", courseService.getActiveCourses());
            model.addAttribute("genders", Student.Gender.values());
            model.addAttribute("statuses", Student.StudentStatus.values());
            return "students/form";
        }
    }

    // ─── Edit Student Form ────────────────────────────────────────────────────────
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        model.addAttribute("courses", courseService.getActiveCourses());
        model.addAttribute("genders", Student.Gender.values());
        model.addAttribute("statuses", Student.StudentStatus.values());
        model.addAttribute("isEdit", true);
        return "students/form";
    }

    // ─── Edit Student Submit ──────────────────────────────────────────────────────
    @PostMapping("/{id}/edit")
    public String updateStudent(@PathVariable Long id,
                                @Valid @ModelAttribute Student student,
                                BindingResult result,
                                @RequestParam(required = false) Long courseId,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("courses", courseService.getActiveCourses());
            model.addAttribute("genders", Student.Gender.values());
            model.addAttribute("statuses", Student.StudentStatus.values());
            model.addAttribute("isEdit", true);
            return "students/form";
        }

        try {
            if (courseId != null) {
                student.setCurrentCourse(courseService.getCourseById(courseId));
            }
            studentService.updateStudent(id, student);
            redirectAttributes.addFlashAttribute("successMessage", "Student updated successfully!");
            return "redirect:/students/" + id;
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("courses", courseService.getActiveCourses());
            model.addAttribute("genders", Student.Gender.values());
            model.addAttribute("statuses", Student.StudentStatus.values());
            model.addAttribute("isEdit", true);
            return "students/form";
        }
    }

    // ─── Delete Student ───────────────────────────────────────────────────────────
    @PostMapping("/{id}/delete")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            studentService.removeStudent(id);
            redirectAttributes.addFlashAttribute("successMessage", "Student removed successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error removing student: " + e.getMessage());
        }
        return "redirect:/students";
    }

    // ─── Search by Student Number ─────────────────────────────────────────────────
    @GetMapping("/search")
    public String searchByNumber(@RequestParam String studentNumber, Model model) {
        return studentService.getStudentByNumber(studentNumber)
                .map(s -> "redirect:/students/" + s.getId())
                .orElseGet(() -> {
                    model.addAttribute("errorMessage", "No student found with number: " + studentNumber);
                    model.addAttribute("students", studentService.getAllStudents());
                    return "students/list";
                });
    }
}
