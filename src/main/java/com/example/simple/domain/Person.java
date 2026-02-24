package com.example.simple.domain;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Person {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    protected Person() {}
    protected Person(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
}