package com.example.gradetracker.controller;

import com.example.gradetracker.model.Student;
import com.example.gradetracker.model.User;
import com.example.gradetracker.service.StudentService;
import com.example.gradetracker.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/teacher")
public class TeacherController {
    private final StudentService studentService;
    private final UserService userService;
    public TeacherController(StudentService studentService, UserService userService){
        this.studentService = studentService; this.userService = userService;
    }

    private boolean isTeacher(HttpSession session){
        var u = (User) session.getAttribute("user");
        return u != null && "TEACHER".equals(u.getRole());
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model){
        if(!isTeacher(session)) return "redirect:/login";
        model.addAttribute("students", studentService.findAll());
        return "teacher_dashboard";
    }

    @GetMapping("/student/add")
    public String addStudentForm(HttpSession session){
        if(!isTeacher(session)) return "redirect:/login";
        return "add_student";
    }

    @PostMapping("/student/add")
    public String addStudent(@RequestParam String name, @RequestParam String roll){
        Student s = new Student();
        s.setName(name); s.setRoll(roll);
        Student saved = studentService.save(s);
        return "redirect:/teacher/dashboard";
    }

    @GetMapping("/student/{id}/edit")
    public String editStudentForm(@PathVariable String id, Model model, HttpSession session){
        if(!isTeacher(session)) return "redirect:/login";
        var sopt = studentService.findById(id);
        if(sopt.isEmpty()) return "redirect:/teacher/dashboard";
        model.addAttribute("student", sopt.get());
        return "edit_student";
    }

    @PostMapping("/student/{id}/edit")
    public String editStudent(@PathVariable String id, @RequestParam String name, @RequestParam String roll){
        var sopt = studentService.findById(id);
        if(sopt.isPresent()){
            Student s = sopt.get();
            s.setName(name); s.setRoll(roll);
            studentService.save(s);
        }
        return "redirect:/teacher/dashboard";
    }

    @PostMapping("/student/{id}/delete")
    public String deleteStudent(@PathVariable String id){
        studentService.deleteById(id);
        return "redirect:/teacher/dashboard";
    }

    @GetMapping("/student/{id}/grades")
    public String editGradesForm(@PathVariable String id, Model model, HttpSession session){
        if(!isTeacher(session)) return "redirect:/login";
        var sopt = studentService.findById(id);
        if(sopt.isEmpty()) return "redirect:/teacher/dashboard";
        model.addAttribute("student", sopt.get());
        return "edit_grades";
    }

    @PostMapping("/student/{id}/grades")
    public String saveGrades(@PathVariable String id, @RequestParam(required=false) String subject,
                             @RequestParam(required=false) Integer marks){
        var sopt = studentService.findById(id);
        if(sopt.isPresent()){
            Student s = sopt.get();
            if(subject != null && subject.length()>0 && marks!=null){
                s.getGrades().put(subject, marks);
            }
            studentService.save(s);
        }
        return "redirect:/teacher/dashboard";
    }

    @PostMapping("/teacher/add")
    public String addTeacher(@RequestParam String username, @RequestParam String password){
        userService.createTeacherAccount(username, password);
        return "redirect:/teacher/dashboard";
    }
}
