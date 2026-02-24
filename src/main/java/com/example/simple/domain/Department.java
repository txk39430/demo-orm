package com.example.simple.domain;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Department {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // simple view: dept has teachers (not owning lifecycle)
    @OneToMany
    private Set<Teacher> teachers = new HashSet<>();

    protected Department() {}
    public Department(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Set<Teacher> getTeachers() { return teachers; }

    public void addTeacher(Teacher t) { teachers.add(t); }
}