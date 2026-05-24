/*
 * MODULE 01: BASICS
 * =================
 * HelloWorld — Your first Java program.
 *
 * JAVA SCRIPT ORGANIZATION
 * ========================
 * Unlike Python, Java does NOT allow top-level code. Every .java file
 * must contain at least one type definition: a class, interface, enum,
 * record, or annotation. All fields, methods, and executable statements
 * must live inside a type. You can define multiple types in one file,
 * but only one may be public, and the filename must match that public
 * type's name. There is no "script" mode — the entry point is always
 * a class with a main() method.
 *
 * KEY CONCEPTS:
 *   - Java source files end with .java
 *   - The class name MUST match the filename
 *   - main() is the entry point: public static void main(String[] args)
 *   - System.out.println() prints text to the console
 *   - Compile: javac FileName.java  → produces FileName.class
 *   - Run:    java FileName        (no .class extension)
 */

// Every Java program is a class.
// The name "HelloWorld" must match the file name "HelloWorld.java".
public class HelloWorld {

    // The JVM calls main() when you run the program.
    // String[] args receives command-line arguments.
    public static void main(String[] args) {
        // Print a line of text to the console.
        System.out.println("Hello, Java 21!");

        // We can also print command-line arguments.
        // Try: java HelloWorld Alice Bob
        if (args.length > 0) {
            System.out.println("Arguments received:");
            for (int i = 0; i < args.length; i++) {
                System.out.println("  [" + i + "] " + args[i]);
            }
        } else {
            System.out.println("No arguments passed.");
        }
    }

    /*
     * HOW TO COMPILE AND RUN:
     *   cd 01_basics
     *   javac HelloWorld.java
     *   java HelloWorld
     *   java HelloWorld Alice Bob
     */
}
