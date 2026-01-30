package com.example.gradetracker.controller;

import com.example.gradetracker.model.User;
import com.example.gradetracker.service.StudentService;
import com.example.gradetracker.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;

@Controller
public class StudentController {
    private final StudentService studentService;
    private final UserService userService;
    public StudentController(StudentService studentService, UserService userService){
        this.studentService = studentService; this.userService = userService;
    }

    @GetMapping("/student/dashboard")
    public String dashboard(HttpSession session, Model model){
        var u = (User) session.getAttribute("user");
        if(u==null || !"STUDENT".equals(u.getRole())) return "redirect:/login";
        var sOpt = studentService.findById(u.getStudentId());
        if(sOpt.isEmpty()) return "redirect:/login";
        model.addAttribute("student", sOpt.get());
        return "student_dashboard";
    }
}
