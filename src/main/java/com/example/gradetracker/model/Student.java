package com.example.gradetracker.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Map;
import java.util.HashMap;

@Document(collection = "students")
public class Student {
    @Id
    private String id;
    private String name;
    private String roll;
    private Map<String, Integer> grades = new HashMap<>();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRoll() { return roll; }
    public void setRoll(String roll) { this.roll = roll; }
    public Map<String, Integer> getGrades() { return grades; }
    public void setGrades(Map<String, Integer> grades) { this.grades = grades; }
}
