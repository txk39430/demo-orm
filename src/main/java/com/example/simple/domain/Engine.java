package com.example.simple.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class Engine {
    private String model;

    protected Engine() {}
    public Engine(String model) { this.model = model; }

    public String getModel() { return model; }
}