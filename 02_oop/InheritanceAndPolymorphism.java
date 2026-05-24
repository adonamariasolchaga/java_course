/*
 * MODULE 02: OOP — Inheritance & Polymorphism
 * =============================================
 *
 * INHERITANCE: a class can EXTEND another class, inheriting its fields/methods.
 *   - Java uses single inheritance (one parent).
 *   - All classes inherit from Object implicitly.
 *
 * POLYMORPHISM: a parent reference can hold a child object.
 *   - Calls to overridden methods resolve at RUNTIME (dynamic dispatch).
 *
 * KEYWORDS: extends, super, @Override, final
 */

// ─── BASE CLASS ───────────────────────────────────────────
class Animal {

    protected String name; // protected = accessible in subclasses

    public Animal(String name) {
        this.name = name;
    }

    public void speak() {
        System.out.println(name + " makes a sound.");
    }

    public final void eat() {
        System.out.println(name + " eats."); // final = cannot be overridden
    }
}

// ─── SUBCLASS ─────────────────────────────────────────────
class Dog extends Animal {

    public Dog(String name) {
        super(name); // calls parent constructor
    }

    @Override // annotation — tells compiler we intend to override
    public void speak() {
        System.out.println(name + " says: Woof!");
    }

    // Dog-specific method
    public void fetch() {
        System.out.println(name + " fetches the ball.");
    }
}

class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }

    @Override
    public void speak() {
        System.out.println(name + " says: Meow!");
    }
}

class Bird extends Animal {

    public Bird(String name) {
        super(name);
    }

    public void speak() {
        System.out.println(name + " says: Tweet!");
    }

    public void fly() {
        System.out.println(name + " flies");
    }
}

// ─── MAIN ─────────────────────────────────────────────────
public class InheritanceAndPolymorphism {

    static void makeItSpeak(Animal a) {
        System.out.println("Animal " + a.name + " speaks: ");
        a.speak();
    }

    public static void main(String[] args) {
        // ─── SIMPLE INHERITANCE ────────────────────────────
        Dog dog = new Dog("Buddy");
        dog.speak(); // overridden
        dog.eat(); // inherited, final
        dog.fetch(); // own method

        // ─── POLYMORPHISM ──────────────────────────────────
        Animal animal = new Dog("Rex"); // parent ref → child object
        animal.speak(); // calls Dog.speak() (runtime dispatch)
        animal.fetch(); // COMPILE ERROR: Animal doesn't have fetch()

        // ─── POLYMORPHIC ARRAY ─────────────────────────────
        Animal[] animals = {
            new Dog("Max"),
            new Cat("Luna"),
            new Dog("Charlie"),
        };

        for (Animal a : animals) {
            a.speak(); // correct method called for each
        }

        // ─── instanceof (modern pattern matching — Java 16+) ──
        Animal someAnimal = new Cat("Whiskers");
        if (someAnimal instanceof Cat c) {
            // pattern variable c
            System.out.println(c.getClass().getSimpleName() + " detected!");
        }

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Create a class `Bird` that extends Animal.
        //             Override speak() to print "<name> says: Tweet!"
        //             Add a method fly() that prints "<name> flies."
        Bird a = new Bird("antonio");
        a.fly();
        a.speak();
        // EXERCISE 2: Create a method `void makeItSpeak(Animal a)` and
        //             call it with a Dog and a Cat object.
        Animal[] c = { new Dog("Bruno"), new Cat("Bu") };
        for (Animal i : c) {
            makeItSpeak(i);
        }
        // EXERCISE 3: Why can't we do animal.fetch() in the polymorphism demo?
        //             Answer in a comment.
        // error: cannot find symbol BECAUSE ANIMAL CLASS DOESN'T HAVE FETCH METHOD
    }
}
