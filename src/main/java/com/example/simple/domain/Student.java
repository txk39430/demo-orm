package com.example.simple.domain;

import jakarta.persistence.Entity;

@Entity
public class Student extends Person {
    private String studentId;

    protected Student() {}
    public Student(String name, String studentId) {
        super(name);
        this.studentId = studentId;
    }

    public String getStudentId() { return studentId; }
}