### Imagine yourself as an architect designing a library for working with geometric shapes. Every shape, be it a square or a circle, has an area, but the formula for calculating it is unique.

#### - To begin, create an abstract Figure class with an abstract double area() method, which will symbolize the ability to calculate area.

#### - Then, create concrete shapes: a Square class, which will store the length of its side, and a Circle class, which will store its radius.

#### - Both of these classes should extend Figure and each implement its own area() method: for Square, it will be side * side, and for Circle, it will be Math.PI * radius * radius.

#### - To test your library, in the main method, create a Square object with a side of 4 and a Circle object with a radius of 3. Then, call the area() method for each of the created shapes and display the result to ensure the calculations are correct.

```java
public class GeometryLauncherApp {
    public static void main(String[] args) {
        // Create objects of specific shapes
        Figure square = new Square(4); // square with side length 4
        Figure circle = new Circle(3); // circle with radius 3

        // Call area() on each shape and print the result
        System.out.println(square.area());
        System.out.println(circle.area());
    }
}
```
