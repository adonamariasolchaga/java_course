/*
 * MODULE 02: OOP — Classes & Objects
 * ====================================
 *
 * A class is a blueprint. An object is an instance of a class.
 *
 * KEYWORDS: class, new, this, constructor, encapsulation (private/public)
 */

// ─── CLASS DEFINITION ─────────────────────────────────────
class Student {

    // Fields (instance variables) — private for encapsulation
    private String name;
    private int age;
    private String major;
    static String university = "MIT"; // static = shared across ALL instances

    // Constructor: special method called with `new`
    public Student(String name, int age, String major) {
        this.name = name; // `this` disambiguates parameter from field
        this.age = age;
        this.major = major;
    }

    // Getters — controlled access to private fields
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Setter with validation
    public void setAge(int age) {
        if (age > 0 && age < 150) {
            this.age = age;
        }
    }

    // Instance method
    public void introduce() {
        System.out.println(
            "Hi, I'm " +
                name +
                ", age " +
                age +
                " from " +
                university +
                "major " +
                major
        );
    }

    // Static method — belongs to the class, not instances
    public static void printUniversity() {
        System.out.println("University: " + university);
    }
}

class Book {

    private String title;
    private String author;
    static int year = 2026;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public int age() {
        return year;
    }
}

// ─── MAIN CLASS TO TEST ───────────────────────────────────
public class ClassesAndObjects {

    public static void main(String[] args) {
        // Create objects using `new`
        Student alice = new Student("Alice", 22, "major1");
        Student bob = new Student("Bob", 24, "major2");

        alice.introduce();
        bob.introduce();

        // Access static field/method via class name
        System.out.println("Both study at " + Student.university);
        Student.printUniversity();

        // Use getter
        System.out.println(alice.getName() + " is " + alice.getAge());

        // Use setter with validation
        bob.setAge(25);
        System.out.println(bob.getName() + " is now " + bob.getAge());

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Add a new field `major` (String) to Student.
        //             Update the constructor and introduce() to include it.
        // DONE
        // EXERCISE 2: Create a class `Book` with title, author, year.
        //             Add a method `age()` that returns 2026 - year.
        //             Instantiate it and print the result.
        Book toy_story = new Book("Toy Story 1", "JKRoling");
        System.out.println("Book year: " + toy_story.age());
        // EXERCISE 3: What's the difference between static and instance fields?
        //             Answer in a comment.
        // Static fields are associated to the class and instance fields are associated to each object of the class
    }
}
