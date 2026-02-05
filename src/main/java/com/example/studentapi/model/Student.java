package com.example.studentapi.model;

// This class represents a Student object in the system
// It is used to store and transfer student data
public class Student {

    // Fields (variables) that describe a student
    private int id;       // unique number to identify each student
    private String name;  // student's name
    private int age;      // student's age

    // Default constructor (required by Spring and JSON conversion)
    // Spring uses this when creating a Student object automatically
    public Student() {}

    // Constructor with parameters to create a Student with values
    public Student(int id, String name, int age){
        this.id = id;       // assign id to this student
        this.name = name;   // assign name to this student
        this.age = age;     // assign age to this student
    }

    // Getter method for id
    // Used to read the student's id
    public int getId() {
        return id;
    }

    // Setter method for id
    // Used to set or change the student's id
    public void setId(int id) {
        this.id = id;
    }

    // Getter method for name
    // Used to read the student's name
    public String getName() {
        return name;
    }

    // Setter method for name
    // Used to set or change the student's name
    public void setName(String name) {
        this.name = name;
    }

    // Getter method for age
    // Used to read the student's age
    public int getAge() {
        return age;
    }

    // Setter method for age
    // Used to set or change the student's age
    public void setAge(int age) {
        this.age = age;
    }
}
