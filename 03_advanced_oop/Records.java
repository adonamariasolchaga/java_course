/*
 * MODULE 03: Advanced OOP — Records (Java 14+)
 * ==============================================
 *
 * RECORD: a transparent carrier for immutable data.
 *   - Automatically generates: constructor, getters, equals(), hashCode(), toString()
 *   - All fields are private final.
 *   - Perfect for DTOs (Data Transfer Objects).
 *
 * Syntax:  record Point(int x, int y) { }
 *   - Getters: p.x(), p.y()   (NOT p.getX())
 *   - You can add custom constructors, static methods, and instance methods.
 */

// ─── BASIC RECORD ─────────────────────────────────────────
record Point(int x, int y) {
    // Compact constructor (no params listed) — for validation
    public Point {
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException(
                "Coordinates must be non-negative"
            );
        }
    }

    // Static factory method
    public static Point origin() {
        return new Point(0, 0);
    }

    // Instance method
    public double distanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }
}

// ─── RECORD WITH GENERICS ─────────────────────────────────
record Pair<A, B>(A first, B second) {}

// ─── RECORD WITH JAVADOC-LIKE COMMENTS ────────────────────
record Person(String name, int age) {
    // Compact constructor with normalization
    public Person {
        if (age < 0) {
            age = 0; // normalize
        }
        // name is automatically assigned
    }
}

record Rectangle(double height, double width) {
    public Rectangle {
        if (height < 0) {
            height = 0;
        }
        if (width < 0) {
            width = 0;
        }
    }

    public double area() {
        return width * height;
    }
}

record Student(String name, int grade) {
    public Student {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException(
                "Grade must be between 0 and 100, got: " + grade
            );
        }
    }
}

public class Records {

    public static void main(String[] args) {
        // ─── USING RECORDS ─────────────────────────────────
        Point p1 = new Point(3, 4);
        Point p2 = new Point(3, 4);
        Point p3 = Point.origin();

        System.out.println("p1 = " + p1); // toString() auto
        System.out.println("p1.x() = " + p1.x()); // getter
        System.out.println("p1.y() = " + p1.y());
        System.out.println("p1 == p2? " + p1.equals(p2)); // equals() auto
        System.out.println("Distance: " + p1.distanceFromOrigin());

        // ─── RECORD WITH GENERICS ──────────────────────────
        Pair<String, Integer> pair = new Pair<>("Alice", 30);
        System.out.println("Pair: " + pair.first() + ", " + pair.second());

        // ─── RECORD WITH NORMALIZATION ─────────────────────
        Person bob = new Person("Bob", -5);
        System.out.println("Bob's age (normalized): " + bob.age());

        // ─── DESTRUCTURING WITH RECORD PATTERNS (Java 21 preview) ──
        // In Java 21, you can destructure records in patterns:
        Object obj = new Point(10, 20);
        if (obj instanceof Point(int x, int y)) {
            System.out.println("Destructured Point: x=" + x + ", y=" + y);
        }

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Create a record `Rectangle` with double length and width.
        //             Add a method area() that returns length * width.
        //             Instantiate it and print area.
        Rectangle rectangle_record = new Rectangle(2, 4);
        System.out.println("Area: " + rectangle_record.area());
        // EXERCISE 2: Create a record `Student` with String name and int grade.
        //             In a compact constructor, ensure grade is between 0 and 100
        //             (throw IllegalArgumentException if not).
        //             Test both valid and invalid values.
        Student legal_std = new Student("Luis", 3);
        Student ilegal_std = new Student("Jaime", -1);
    }
}
