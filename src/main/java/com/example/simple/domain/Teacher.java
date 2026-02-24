package com.example.simple.domain;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Teacher extends Person {
    private String specialty;

    // Association (Teacher knows Students) - simple unidirectional ManyToMany
    @ManyToMany
    @JoinTable(
            name = "teacher_students",
            joinColumns = @JoinColumn(name = "teacher_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    private Set<Student> students = new HashSet<>();

    //  Aggregation (Teacher belongs to a Department, but teacher can exist without it)
    @ManyToOne
    private Department department; // nullable -> can be null

    protected Teacher() {}
    public Teacher(String name, String specialty) {
        super(name);
        this.specialty = specialty;
    }

    public String getSpecialty() { return specialty; }
    public Set<Student> getStudents() { return students; }
    public Department getDepartment() { return department; }

    public void addStudent(Student s) { students.add(s); }
    public void setDepartment(Department d) { this.department = d; }
}