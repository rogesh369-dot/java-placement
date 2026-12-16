
import java.util.ArrayList;

abstract class Shape {
    String name;
    Shape(String name) {
        this.name = name;
    }
    abstract double area();
}

class Circle extends Shape {
    double radius;
    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base;
    double height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeAreaCalculator {
    public static void main(String[] args) {

        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5));
        shapes.add(new Rectangle(10, 6));
        shapes.add(new Triangle(8, 5));
        double largestArea = 0;
        Shape largestShape = null;
        System.out.println("----- Shape Areas -----");
        for (Shape s : shapes) {
            double a = s.area();
            System.out.println(s.name + " Area: " + a);
            if (a > largestArea) {
                largestArea = a;
                largestShape = s;
            }
        }

        System.out.println("\n----- Largest Shape -----");
        System.out.println("Shape: " + largestShape.name);
        System.out.println("Largest Area: " + largestArea);
    }
}
