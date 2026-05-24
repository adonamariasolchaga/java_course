/*
 * MODULE 02: OOP — Abstract Classes
 * ===================================
 *
 * ABSTRACT CLASS: a class that CANNOT be instantiated.
 *   - May contain abstract methods (no body) that subclasses MUST implement.
 *   - May also contain concrete (implemented) methods.
 *   - Used for "template method" pattern.
 *
 * KEYWORDS: abstract
 */

// ─── ABSTRACT CLASS ───────────────────────────────────────
abstract class Shape {

    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    // Abstract method — no body, subclasses MUST override
    public abstract double area();

    // Abstract method — no body, subclasses MUST override
    public abstract double perimeter();

    // Concrete method — shared implementation
    public String getColor() {
        return color;
    }

    // Template method — defines a skeleton algorithm
    public void describe() {
        System.out.println(
            "This " +
                color +
                " " +
                getClass().getSimpleName() +
                " has area " +
                area()
        );
    }
}

// ─── CONCRETE SUBCLASSES ──────────────────────────────────
class Circle extends Shape {

    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {

    private double width, height;

    public Rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width * height);
    }
}

class Triangle extends Shape {

    private double base;
    private double height;

    public Triangle(String color, double base, double height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    @Override
    public double perimeter() {
        return 0;
    }
}

// ─── MAIN ─────────────────────────────────────────────────
public class AbstractClasses {

    public static void main(String[] args) {
        // Shape s = new Shape("red");  // COMPILE ERROR — abstract class

        Shape circle = new Circle("blue", 5.0);
        Shape rectangle = new Rectangle("red", 4.0, 6.0);
        Shape triangle = new Triangle("purple", 8, 2);

        circle.describe();
        rectangle.describe();
        triangle.describe();

        // Polymorphism in action
        Shape[] shapes = { circle, rectangle, triangle };
        double total = 0;
        for (Shape s : shapes) {
            total += s.area();
        }
        System.out.println("Total area: " + total);

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Create a class `Triangle` extending Shape.
        //             Constructor: Triangle(String color, double base, double height)
        //             area() = 0.5 * base * height
        //             Instantiate it and call describe().
        // Done
        // EXERCISE 2: Why can't we do `new Shape("red")`?
        //             Answer in a comment.
        // error: Shape is abstract; cannot be instantiated
        // EXERCISE 3: Add an abstract method perimeter() to Shape
        //             and implement it in Circle and Rectangle.
        // Failure if triangle does not define perimeter: AbstractClasses.java:88: error: Triangle is not abstract and does not override abstract method perimeter() in Shape
        System.out.println(
            "Circle perimeter: " +
                circle.perimeter() +
                " rectangle perimeter: " +
                rectangle.perimeter()
        );
    }
}
