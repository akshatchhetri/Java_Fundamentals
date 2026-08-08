/**
 * OOPConceptsDemo.java
 *
 * Demonstrates core object-oriented programming concepts in Java:
 * encapsulation, inheritance, polymorphism, and abstraction.
 */
public class OOPConceptsDemo {

    // --- Abstraction: base class defines a contract, doesn't implement details ---
    abstract static class Shape {
        abstract double area();

        void describe() {
            System.out.printf("%s has area: %.2f%n", getClass().getSimpleName(), area());
        }
    }

    // --- Inheritance + Encapsulation: private fields, public getters ---
    static class Circle extends Shape {
        private final double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        double getRadius() {
            return radius;
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        private final double width;
        private final double height;

        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        double area() {
            return width * height;
        }
    }

    public static void main(String[] args) {
        // --- Polymorphism: same method call (area/describe), different behavior ---
        Shape[] shapes = {
            new Circle(4.0),
            new Rectangle(3.0, 5.0)
        };

        for (Shape shape : shapes) {
            shape.describe();
        }
    }
}
