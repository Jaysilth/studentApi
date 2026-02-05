package com.example.studentapi.controller;

import com.example.studentapi.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

// @RestController means this class will handle web requests
// and return data (JSON or text) instead of HTML pages
@RestController

// All URLs in this controller will start with /students
// Example: http://localhost:8080/students
@RequestMapping("/students")
public class StudentController {

    // This list acts like a fake database to store Student objects in memory
    private List<Student> students = new ArrayList<>();

    // Handles GET requests to /students
    // Example: http://localhost:8080/students
    // Returns the list of all students as JSON
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // Handles POST requests to /students
    // This version accepts form data from an HTML form (not JSON)
    // "application/x-www-form-urlencoded" is the format used by HTML forms
    @PostMapping(consumes = "application/x-www-form-urlencoded")
    public String addStudent(Student student) {

        // Add the new student to the list
        students.add(student);

        // Return a confirmation message
        return "Student added successfully";
    }

    // Handles GET requests to /students/{id}
    // Example: http://localhost:8080/students/1
    // @PathVariable takes the id value from the URL
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {

        // Search through the list to find a student with the given id
        return students.stream()
                .filter(s -> s.getId() == id) // keep only students with matching id
                .findFirst()                  // get the first match
                .orElse(null);                // return null if no student is found
    }

    // Handles DELETE requests to /students/{id}
    // Example: DELETE http://localhost:8080/students/1
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        // Remove any student whose id matches the given id
        students.removeIf(s -> s.getId() == id);

        // Return confirmation message
        return "Student deleted";
    }
}
