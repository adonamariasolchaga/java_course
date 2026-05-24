/*
 * MODULE 05: Exceptions & I/O — Exceptions
 * ==========================================
 *
 * EXCEPTION: an event that disrupts normal program flow.
 *
 * HIERARCHY: Throwable → Exception (checked) | RuntimeException (unchecked)
 *            Throwable → Error (fatal, not meant to be caught)
 *
 * Checked:   must be caught or declared (throws). e.g. IOException, SQLException
 * Unchecked: RuntimeException and subclasses. e.g. NullPointerException, IllegalArgumentException
 *
 * KEYWORDS: try, catch, finally, throw, throws, try-with-resources (AutoCloseable)
 */

import java.io.*;

public class Exceptions {

    // ─── CHECKED EXCEPTION ────────────────────────────────
    static int readIntFromFile(String path) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            return Integer.parseInt(reader.readLine());
        } // reader is auto-closed (try-with-resources)
    }

    // ─── UNCHECKED EXCEPTION ──────────────────────────────
    static int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed");
        }
        return a / b;
    }

    // ─── CUSTOM EXCEPTION ─────────────────────────────────
    static class InsufficientFundsException extends RuntimeException {
        public InsufficientFundsException(String message) {
            super(message);
        }
    }

    static void withdraw(double balance, double amount) {
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Need $" + amount + " but only have $" + balance);
        }
        System.out.println("Withdrew $" + amount);
    }

    public static void main(String[] args) {
        // ─── TRY-CATCH ────────────────────────────────────
        try {
            int result = readIntFromFile("nonexistent.txt");
            System.out.println("Result: " + result);
        } catch (IOException e) {
            System.out.println("Caught IOException: " + e.getMessage());
        }

        // ─── MULTI-CATCH (Java 7+) ─────────────────────────
        try {
            int x = divide(10, 0);
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Caught: " + e.getClass().getSimpleName()
                + " — " + e.getMessage());
        }

        // ─── FINALLY ───────────────────────────────────────
        try {
            System.out.println("In try block");
        } finally {
            System.out.println("Finally always runs");
        }

        // ─── CUSTOM EXCEPTION ──────────────────────────────
        try {
            withdraw(100.0, 150.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Custom exception: " + e.getMessage());
        }

        // ─── TRY-WITH-RESOURCES DEMO ───────────────────────
        // See: readIntFromFile() above uses it.
        // Any class implementing AutoCloseable can be used.

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Create a custom checked exception InvalidAgeException.
        //             Write a method setAge(int age) that throws it if age < 0 or age > 150.
        //             Catch it in main().
        // EXERCISE 2: Write a try-catch that handles NumberFormatException
        //             when parsing Integer.parseInt("not-a-number").
        // EXERCISE 3: What's the difference between checked and unchecked exceptions?
        //             When should you use each?
        //             Answer in a comment.
    }
}
