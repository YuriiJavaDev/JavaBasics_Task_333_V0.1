package com.yurii.pavlenko.geometry.types;

import com.yurii.pavlenko.geometry.Figure;

/**
 * Concrete implementation of a circle.
 */
public class Circle extends Figure {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}