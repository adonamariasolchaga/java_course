/*
 * MODULE 04: Generics & Collections — Generics
 * ==============================================
 *
 * GENERICS: parameterized types — enables type-safe code without casting.
 *
 * Syntax:  class Box<T> { ... }
 *   - T = type parameter (convention: T, E, K, V)
 *   - Bounded: <T extends Number>
 *   - Wildcards: <?>, <? extends Type>, <? super Type>
 */

import java.util.ArrayList;
import java.util.List;

// ─── GENERIC CLASS ────────────────────────────────────────
class Box<T> {
    private T content;

    public Box(T content) {
        this.content = content;
    }

    public T get() {
        return content;
    }

    public void set(T content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Box containing: " + content;
    }
}

// ─── GENERIC METHOD ───────────────────────────────────────
class Utils {
    // Type parameter <T> is declared before the return type
    public static <T> T identity(T value) {
        return value;
    }

    // Bounded type parameter — T must be Number or subclass
    public static <T extends Number> double doubleValue(T num) {
        return num.doubleValue();
    }

    // Wildcard — accepts any List
    public static void printAll(List<?> list) {
        for (Object elem : list) {
            System.out.print(elem + " ");
        }
        System.out.println();
    }

    // Upper-bounded wildcard — read only
    public static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }

    // Lower-bounded wildcard — write only (can add Integer to List<? super Integer>)
    public static void addInts(List<? super Integer> list) {
        list.add(1);
        list.add(2);
        list.add(3);
    }
}

public class Generics {
    public static void main(String[] args) {
        // ─── GENERIC CLASS ─────────────────────────────────
        Box<String>  stringBox = new Box<>("Hello Generics!");
        Box<Integer> intBox    = new Box<>(42);

        System.out.println(stringBox.get());  // no cast needed
        System.out.println(intBox.get());

        // Compile-time safety:
        // Box<Integer> bad = new Box<String>("oops");  // COMPILE ERROR

        // ─── GENERIC METHOD ────────────────────────────────
        String same = Utils.identity("returned");
        System.out.println(same);

        System.out.println("doubleValue(10) = " + Utils.doubleValue(10));

        // ─── WILDCARDS ─────────────────────────────────────
        List<Integer> ints = List.of(1, 2, 3);
        List<String>  strs = List.of("a", "b", "c");

        Utils.printAll(ints);
        Utils.printAll(strs);

        System.out.println("Sum of ints = " + Utils.sum(ints));

        // Lower-bounded wildcard
        List<Number> nums = new ArrayList<>();
        Utils.addInts(nums);
        System.out.println("nums = " + nums);

        // ─── TYPE ERASURE NOTE ─────────────────────────────
        // At runtime, Box<String> and Box<Integer> are both just Box.
        // Generics are a compile-time feature only.
        // System.out.println(stringBox instanceof Box<String>);  // COMPILE ERROR

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Create a generic class `Pair<T, U>` that holds two values.
        //             Instantiate it as Pair<String, Integer>.
        // EXERCISE 2: Write a generic method `max` that takes two Comparable<T>
        //             values and returns the larger one.
        //             Test with Integer and String.
        // EXERCISE 3: Why does `new Box<String>("x") instanceof Box<String>` fail?
        //             What is "type erasure"?
        //             Answer in a comment.
    }
}
