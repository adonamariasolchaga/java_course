/*
 * MODULE 03: Advanced OOP — Enum Types
 * ======================================
 *
 * ENUM: a special type that defines a fixed set of constants.
 *   - Enums are classes — they can have fields, constructors, methods.
 *   - All enums implicitly extend java.lang.Enum.
 *   - Cannot be instantiated with `new`.
 *
 * Use enums instead of int/String constants for type safety.
 */

// ─── SIMPLE ENUM ──────────────────────────────────────────
enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;
}

// ─── ENUM WITH FIELDS, CONSTRUCTOR, METHODS ───────────────
enum Planet {
    MERCURY(3.303e23, 2.4397e6),
    VENUS  (4.869e24, 6.0518e6),
    EARTH  (5.976e24, 6.37814e6),
    MARS   (6.421e23, 3.3972e6),
    JUPITER(1.9e27,   7.1492e7),
    SATURN (5.688e26, 6.0268e7),
    URANUS (8.686e25, 2.5559e7),
    NEPTUNE(1.024e26, 2.4746e7);

    private final double mass;    // in kg
    private final double radius;  // in meters

    Planet(double mass, double radius) {
        this.mass   = mass;
        this.radius = radius;
    }

    public double mass()     { return mass; }
    public double radius()   { return radius; }

    // Universal gravitational constant (m^3 kg^-1 s^-2)
    public static final double G = 6.67430e-11;

    public double surfaceGravity() {
        return G * mass / (radius * radius);
    }

    public double surfaceWeight(double otherMass) {
        return otherMass * surfaceGravity();
    }
}

// ─── ENUM THAT IMPLEMENTS AN INTERFACE ────────────────────
interface Describable {
    String describe();
}

enum Color implements Describable {
    RED, GREEN, BLUE;

    @Override
    public String describe() {
        return this.name().toLowerCase() + " (0x" 
            + switch (this) {
                case RED   -> "FF0000";
                case GREEN -> "00FF00";
                case BLUE  -> "0000FF";
            } + ")";
    }
}

public class EnumTypes {
    public static void main(String[] args) {
        // ─── BASIC ENUM USAGE ──────────────────────────────
        Day today = Day.WEDNESDAY;

        switch (today) {
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY ->
                System.out.println(today + " is a weekday.");
            case SATURDAY, SUNDAY ->
                System.out.println(today + " is a weekend!");
        }

        // ─── ITERATING ─────────────────────────────────────
        System.out.println("\nAll days:");
        for (Day d : Day.values()) {
            System.out.println("  " + d.ordinal() + ": " + d);
        }

        // ─── ENUM WITH METHODS ─────────────────────────────
        double earthMass = 75.0;  // 75 kg
        System.out.println("\nYour weight on planets:");
        for (Planet p : Planet.values()) {
            System.out.printf("  %-8s %6.2f kg%n",
                p, p.surfaceWeight(earthMass));
        }

        // ─── ENUM IMPLEMENTING INTERFACE ───────────────────
        System.out.println("\nColors:");
        for (Color c : Color.values()) {
            System.out.println("  " + c.describe());
        }

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Create an enum `HttpStatus` with OK(200),
        //             NOT_FOUND(404), INTERNAL_ERROR(500).
        //             Add an int field `code` and a getter.
        //             Print each status and its code.
        // EXERCISE 2: Add a method `isWeekend()` to Day that returns boolean.
        //             Call it for SATURDAY and MONDAY.
        // EXERCISE 3: Compare enum with int constants.
        //             Why is using an enum better than public static final int?
    }
}
