package com.yurii.pavlenko.geometry.types;

import com.yurii.pavlenko.geometry.Figure;

/**
 * Concrete implementation of a square.
 */
public class Square extends Figure {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }
}