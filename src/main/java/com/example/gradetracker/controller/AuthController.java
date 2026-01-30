package com.example.gradetracker.controller;

import com.example.gradetracker.model.User;
import com.example.gradetracker.model.Student;
import com.example.gradetracker.service.UserService;
import com.example.gradetracker.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {
    private final UserService userService;
    private final StudentService studentService;
    public AuthController(UserService userService, StudentService studentService){
        this.userService = userService; this.studentService = studentService;
    }

    @GetMapping({"/", "/login"})
    public String loginPage() { return "login"; }

    @GetMapping("/signup")
    public String signupPage() { return "signup"; }

    @PostMapping("/signup")
    public String signup(@RequestParam String username, @RequestParam String password,
                         @RequestParam String role, Model model){
        if(userService.findByUsername(username).isPresent()){
            model.addAttribute("error", "Username already exists");
            return "signup";
        }
        if("TEACHER".equals(role)){
            userService.createTeacherAccount(username, password);
        } else {
            Student s = new Student();
            s.setName(username);
            s.setRoll("");
            Student saved = studentService.save(s);
            userService.createStudentAccount(username, password, saved.getId());
        }
        return "redirect:/login?signupSuccess";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpSession session, Model model){
        var opt = userService.findByUsername(username);
        if(opt.isEmpty() || !userService.checkPassword(opt.get(), password)){
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
        session.setAttribute("user", opt.get());
        if("TEACHER".equals(opt.get().getRole())) return "redirect:/teacher/dashboard";
        else return "redirect:/student/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login?logout";
    }
}
