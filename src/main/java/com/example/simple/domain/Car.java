package com.example.simple.domain;

import jakarta.persistence.*;

@Entity
public class Car {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;

    //  Composition: Engine is part of Car row (cannot exist alone)
    @Embedded
    private Engine engine;

    protected Car() {}
    public Car(String brand, String engineModel) {
        this.brand = brand;
        this.engine = new Engine(engineModel);
    }

    public Long getId() { return id; }
    public String getBrand() { return brand; }
    public Engine getEngine() { return engine; }
}