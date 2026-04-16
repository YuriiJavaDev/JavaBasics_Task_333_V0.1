package com.yurii.pavlenko.app;

import com.yurii.pavlenko.geometry.Figure;
import com.yurii.pavlenko.geometry.types.Square;
import com.yurii.pavlenko.geometry.types.Circle;

/**
 * Entry point for testing the geometry library.
 */
public class GeometryLauncherApp {

    public static void main(String[] args) {
        // Polymorphism: using Figure references for specific shapes
        Figure square = new Square(4);
        Figure circle = new Circle(3);

        // Printing results
        System.out.println(square.area());
        System.out.println(circle.area());
    }
}