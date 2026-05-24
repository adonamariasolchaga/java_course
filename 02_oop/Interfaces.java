/*
 * MODULE 02: OOP — Interfaces
 * ==============================
 *
 * INTERFACE: a contract that classes IMPLEMENT.
 *   - All methods are implicitly public.
 *   - Before Java 8: only abstract methods.
 *   - Java 8+: default methods (with body) + static methods.
 *   - Java 9+: private methods in interfaces.
 *
 * A class can implement MULTIPLE interfaces (unlike extends).
 *
 * KEYWORDS: interface, implements, default, static
 */

// ─── INTERFACE DEFINITIONS ────────────────────────────────
interface Flyable {
    void fly(); // implicitly public abstract

    // default method (Java 8+) — implementing classes inherit it
    default void takeOff() {
        System.out.println(getClass().getSimpleName() + " takes off.");
    }

    // static method (Java 8+)
    static boolean isFlyingObject() {
        return true;
    }
}

interface Swimmable {
    void swim();
}

interface Eatable {
    void eat();
}

// ─── IMPLEMENTING MULTIPLE INTERFACES ─────────────────────
class Duck implements Flyable, Swimmable, Eatable {

    private String name;

    public Duck(String name) {
        this.name = name;
    }

    @Override
    public void fly() {
        System.out.println(name + " flies with wings.");
    }

    @Override
    public void swim() {
        System.out.println(name + " swims on the pond.");
    }

    @Override
    public void eat() {
        System.out.println(getClass().getSimpleName() + " eats bugs.");
    }
}

class Airplane implements Flyable {

    @Override
    public void fly() {
        System.out.println("Airplane flies with engines.");
    }

    // takeOff() is inherited as default — we can override it
    @Override
    public void takeOff() {
        System.out.println("Airplane needs runway to take off.");
    }
}

// ─── FUNCTIONAL INTERFACE (exactly one abstract method) ───
// Used with lambdas (see Module 07)
@FunctionalInterface
interface Calculator {
    int operate(int a, int b);
    // Only ONE abstract method allowed in a FunctionalInterface
}

class Fish implements Swimmable {

    @Override
    public void swim() {
        System.out.println("Fish allways swim");
    }
}

// ─── MAIN ─────────────────────────────────────────────────
public class Interfaces {

    public static void main(String[] args) {
        Duck duck = new Duck("Donald");
        duck.fly();
        duck.swim();
        duck.takeOff(); // inherited default

        Airplane plane = new Airplane();
        plane.fly();
        plane.takeOff(); // overridden default

        System.out.println("Is flying? " + Flyable.isFlyingObject());

        // ─── FUNCTIONAL INTERFACE with anonymous class (pre-lambda) ──
        Calculator add = new Calculator() {
            @Override
            public int operate(int a, int b) {
                return a + b;
            }
        };
        System.out.println("Anonymous calc: " + add.operate(3, 4));

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Create an interface `Eatable` with method eat().
        //             Make Duck implement it and print "Duck eats bugs."
        duck.eat();
        // EXERCISE 2: Create a class `Fish` that implements Swimmable only.
        //             Implement swim() and instantiate it.
        Fish fish_obj = new Fish();
        fish_obj.swim();
        // EXERCISE 3: Why is Calculator annotated @FunctionalInterface?
        //             What restriction does it enforce?
        //             Answer in a comment.
        // Only one abstract method per funtional interface
    }
}
