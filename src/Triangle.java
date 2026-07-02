package com.example.project;

public class Triangle implements com.example.project.Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        if (base < 0) {
            throw new IllegalArgumentException("La base no puede ser negativa.");
        }
        if (height < 0) {
            throw new IllegalArgumentException("La altura no puede ser negativa.");
        }

        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return (this.base * this.height) / 2.0;
    }
}
