/*
 * MODULE 07: Functional — Lambdas (Java 8+)
 * ===========================================
 *
 * LAMBDA: a concise way to represent an anonymous function.
 *
 * Syntax:  (parameters) -> body
 *   - (int a, int b) -> a + b
 *   - (String s) -> { return s.length(); }
 *   - () -> System.out.println("Hi")
 *
 * Lambdas work with Functional Interfaces (single abstract method).
 *
 * Common built-in functional interfaces (java.util.function):
 *   Function<T,R>   : T → R       (apply)
 *   Predicate<T>    : T → boolean  (test)
 *   Consumer<T>     : T → void     (accept)
 *   Supplier<T>     : () → T       (get)
 *   UnaryOperator<T>: T → T        (apply)
 *   BinaryOperator<T>: (T,T) → T   (apply)
 */

import java.util.function.*;
import java.util.List;

public class Lambdas {

    public static void main(String[] args) {
        // ─── FUNCTIONAL INTERFACE IN ACTION ────────────────
        // Instead of anonymous class:
        //   new Comparator<String>() { compare(...) { ... } }

        // Predicate — tests a condition
        Predicate<String> isEmpty = s -> s.isEmpty();
        System.out.println("isEmpty(\"\")  = " + isEmpty.test(""));
        System.out.println("isEmpty(\"hi\") = " + isEmpty.test("hi"));

        // Function — transforms input to output
        Function<String, Integer> lengthFn = s -> s.length();
        System.out.println("length of \"Java\" = " + lengthFn.apply("Java"));

        // Consumer — consumes a value, returns nothing
        Consumer<String> printer = s -> System.out.println("  Msg: " + s);
        printer.accept("Hello from Consumer!");

        // Supplier — supplies a value, takes nothing
        Supplier<Double> random = () -> Math.random();
        System.out.println("Random: " + random.get());
        System.out.println("Random: " + random.get());

        // UnaryOperator — input and output are the same type
        UnaryOperator<String> shout = s -> s.toUpperCase() + "!";
        System.out.println(shout.apply("hello"));

        // BinaryOperator — two inputs, one output, all same type
        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        System.out.println("3 * 7 = " + multiply.apply(3, 7));

        // ─── LAMBDA WITH STREAMS ───────────────────────────
        List<String> names = List.of("Alice", "Bob", "Charlie", "Diana");

        // filter + forEach with lambdas
        System.out.println("\nNames starting with 'A' or 'C':");
        names.stream()
            .filter(name -> name.startsWith("A") || name.startsWith("C"))
            .forEach(name -> System.out.println("  " + name));

        // ─── CUSTOM FUNCTIONAL INTERFACE ───────────────────
        // Defined inline as lambda
        Greeter greeter = (name, times) -> {
            for (int i = 0; i < times; i++) {
                System.out.println("Hello, " + name + "!");
            }
        };
        greeter.greet("Alice", 3);

        // ─── LAMBDA VARIABLE CAPTURE ──────────────────────
        // Lambdas can capture effectively-final variables.
        String prefix = ">>> ";
        Consumer<String> prefixedPrint = s -> System.out.println(prefix + s);
        // prefix = "changed";  // would cause compile error — not effectively final
        prefixedPrint.accept("captured variable");

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Use BinaryOperator<String> to concatenate two strings
        //             with a space between them. Test with "Hello" and "World".
        // EXERCISE 2: Use Function<String, String> to reverse a string.
        //             Test: apply("Java") → "avaJ".
        // EXERCISE 3: Given List.of(1, 2, 3, 4, 5), use a lambda with
        //             .map() and .forEach() to print each number squared.
    }

    @FunctionalInterface
    interface Greeter {
        void greet(String name, int times);
    }
}
