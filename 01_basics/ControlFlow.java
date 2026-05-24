/*
 * MODULE 01: BASICS — Control Flow
 * =================================
 *
 * Java has the usual control-flow constructs plus modern additions.
 *
 * OLD: if/else, for, while, do-while, switch (statement)
 * NEW modern switch (expression + pattern matching — Java 14/17/21)
 */

public class ControlFlow {

    public static void main(String[] args) {
        // ─── IF / ELSE ───────────────────────────────────────
        int score = 85;
        String grade;
        if (score >= 90) {
            grade = "A";
        } else if (score >= 75) {
            grade = "B";
        } else {
            grade = "C";
        }
        System.out.println("Score: " + score + " → Grade: " + grade);

        // ─── TERNARY OPERATOR ────────────────────────────────
        int age = 20;
        String status = (age >= 18) ? "adult" : "minor";
        System.out.println("Age " + age + " → " + status);

        // ─── FOR LOOP ────────────────────────────────────────
        System.out.print("for loop:  ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // ─── ENHANCED FOR (for-each) ─────────────────────────
        System.out.print("for-each:  ");
        int[] numbers = { 10, 20, 30, 40, 50 };
        for (int n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println();

        // ─── WHILE LOOP ──────────────────────────────────────
        System.out.print("while:     ");
        int count = 0;
        while (count < 3) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println();

        // ─── MODERN SWITCH (expression — Java 14+, pattern matching — Java 21)
        // Old-style switch returns a value via arrow syntax (no fall-through).
        String day = "MONDAY";
        int dayLength = switch (day) {
            case "MONDAY", "FRIDAY", "SUNDAY" -> 6;
            case "TUESDAY" -> 7;
            case "THURSDAY", "SATURDAY" -> 8;
            case "WEDNESDAY" -> 9;
            default -> throw new IllegalArgumentException(
                "Invalid day: " + day
            );
        };
        System.out.println(day + " has " + dayLength + " letters.");

        // ─── SWITCH PATTERN MATCHING (Java 21 preview/stable) ──
        Object obj = "Hello, Java 21!";
        String result = switch (obj) {
            case Integer i -> "Integer: " + i;
            case String s -> "String (" + s.length() + " chars): " + s;
            case null -> "null";
            default -> "Unknown type: " + obj.getClass().getSimpleName();
        };
        System.out.println("Pattern match: " + result);

        // ─── GUARDED PATTERNS (Java 21) ──────────────────────
        Object value = 42;
        String guarded = switch (value) {
            case Integer i when i > 0 -> "Positive integer: " + i;
            case Integer i -> "Non-positive integer: " + i;
            case String s -> "String: " + s;
            case null -> "null";
            default -> "Other";
        };
        System.out.println("Guarded: " + guarded);

        // ─── EXERCISES ──────────────────────────────────────
        // EXERCISE 1: Write a for loop that prints EVEN numbers from 2 to 10.
        System.out.println("ControlFLow - Exercise 1");
        for (Integer a = 2; a < 11; a += 2) {
            System.out.println(a);
        }
        // EXERCISE 2: Use a switch expression to map a String month ("JAN".."DEC")
        //             to the number of days. Print the result for "FEB".
        System.out.println("ControlFlow - Exercise 2");
        String month = "FEB";
        Integer n_days = switch (month) {
            case "JAN", "MARC", "MAY", "JUL", "AUG", "OCT", "DEC" -> 31;
            case "FEB" -> 28;
            default -> 30;
        };
        System.out.println(month + " has " + n_days + " days");
        // EXERCISE 3: Use pattern-matching switch on an Object that is a
        //             List (java.util.List). Print the list size.
        //             (Hint: List l = java.util.List.of(1,2,3))
        System.out.println("ControlFlow - Exercise 3");
        Object input = java.util.List.of();
        String size_msg = switch (input) {
            case java.util.List a -> "List of length " + a.size();
            default -> "Unknown type " + input.getClass();
        };
        System.out.println(size_msg);
    }
}
