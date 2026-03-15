package com.kdu.sms.controller;

import com.kdu.sms.service.CourseService;
import com.kdu.sms.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final StudentService studentService;
    private final CourseService courseService;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalStudents", studentService.countAll());
        model.addAttribute("activeStudents", studentService.countActive());
        model.addAttribute("totalCourses", courseService.countAll());
        model.addAttribute("recentStudents", studentService.getAllStudents()
                .stream().limit(5).toList());
        return "index";
    }
}
