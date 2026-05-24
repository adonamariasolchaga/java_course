/*
 * MODULE 03: Advanced OOP — Sealed Classes (Java 17+)
 * =====================================================
 *
 * SEALED CLASS: restricts WHICH classes can extend/implement it.
 *   - permits clause lists the allowed subclasses.
 *   - Subclasses must be: final, sealed, or non-sealed.
 *
 * Benefits: exhaustive pattern matching — the compiler knows all subtypes.
 *
 * KEYWORDS: sealed, permits, non-sealed
 */

// ─── SEALED CLASS ─────────────────────────────────────────
sealed abstract class Vehicle permits Car, Truck, Motorcycle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public abstract void drive();
}

// Subclass must be final — no further extension
final class Car extends Vehicle {
    public Car(String brand) {
        super(brand);
    }

    @Override
    public void drive() {
        System.out.println(brand + " car drives on roads.");
    }
}

// Another final subclass
final class Truck extends Vehicle {
    public Truck(String brand) {
        super(brand);
    }

    @Override
    public void drive() {
        System.out.println(brand + " truck hauls cargo.");
    }
}

// non-sealed — allows unknown subclasses
non-sealed class Motorcycle extends Vehicle {
    public Motorcycle(String brand) {
        super(brand);
    }

    @Override
    public void drive() {
        System.out.println(brand + " motorcycle leans into turns.");
    }
}

// ─── SEALED INTERFACE ─────────────────────────────────────
sealed interface Shape permits CircleS, RectangleS {}

record CircleS(double radius) implements Shape {}
record RectangleS(double width, double height) implements Shape {}

public class SealedClasses {
    public static void main(String[] args) {
        // ─── SEALED CLASS USAGE ────────────────────────────
        Vehicle v1 = new Car("Toyota");
        Vehicle v2 = new Truck("Volvo");
        Vehicle v3 = new Motorcycle("Harley");

        v1.drive();
        v2.drive();
        v3.drive();

        // ─── EXHAUSTIVE SWITCH (no default needed!) ────────
        String description = switch (v1) {
            case Car c        -> "Car: " + c.brand;
            case Truck t      -> "Truck: " + t.brand;
            case Motorcycle m -> "Motorcycle: " + m.brand;
            // No default needed — the switch is exhaustive!
        };
        System.out.println(description);

        // Try changing v1 to v2 or v3 above to see it still works.

        // ─── SEALED INTERFACE EXHAUSTIVE ────────────────────
        Shape shape = new CircleS(5.0);
        double area = switch (shape) {
            case CircleS c    -> Math.PI * c.radius() * c.radius();
            case RectangleS r -> r.width() * r.height();
        };
        System.out.println("Shape area: " + area);

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Add a new subclass `Bus extends Vehicle`.
        //             (It won't compile because Vehicle is sealed —
        //             you'd need to add Bus to the permits clause.)
        //             Try it and observe the compile error, then fix it.
        // EXERCISE 2: Why is no default case needed in the switch above?
        //             Answer in a comment.
        // EXERCISE 3: Create a sealed interface `Animal` with permits DogS, CatS
        //             and implement them as records.
        //             Write an exhaustive switch that returns their sound.
    }
}
