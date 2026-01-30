package com.example.gradetracker.service;

import com.example.gradetracker.model.Student;
import com.example.gradetracker.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo){ this.repo = repo; }

    public Student save(Student s){ return repo.save(s); }
    public Optional<Student> findById(String id){ return repo.findById(id); }
    public List<Student> findAll(){ return repo.findAll(); }
    public void deleteById(String id){ repo.deleteById(id); }
}
