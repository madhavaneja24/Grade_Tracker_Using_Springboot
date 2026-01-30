package com.example.gradetracker.repository;

import com.example.gradetracker.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository<Student, String> {
}
