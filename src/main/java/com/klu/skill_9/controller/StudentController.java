package com.klu.skill_9.controller;


import org.springframework.web.bind.annotation.*;

import com.klu.skill_9.exception.InvalidInputException;
import com.klu.skill_9.exception.StudentNotFoundException;
import com.klu.skill_9.model.Student;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id) {

        if (id <= 0) {
            throw new InvalidInputException("Student ID must be positive");
        }

        if (id != 1) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return new Student(1, "Vyshnavi", "AI & Data Science");
    }
}