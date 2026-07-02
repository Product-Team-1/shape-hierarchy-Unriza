package com.example.project;

public class Rectangle implements com.example.project.Shape {
    // Atributos privados
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        // Almacena los parámetros en los atributos
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        // Valida que el ancho y el alto sean positivos
        if (this.width <= 0 || this.height <= 0) {
            return 0;
        }
        // Si son positivos, calcula y retorna el área
        return this.width * this.height;
    }
}
