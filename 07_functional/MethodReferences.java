/*
 * MODULE 07: Functional — Method References (Java 8+)
 * =====================================================
 *
 * METHOD REFERENCE: shorthand for a lambda that calls an existing method.
 *
 * Four kinds:
 *   Type::staticMethod        →  Math::max  ≡  (a, b) -> Math.max(a, b)
 *   instance::instanceMethod  →  System.out::println  ≡  x -> System.out.println(x)
 *   Type::instanceMethod      →  String::length  ≡  (s) -> s.length()
 *   Type::new                 →  ArrayList::new  ≡  () -> new ArrayList<>()
 */

import java.util.*;
import java.util.stream.*;

public class MethodReferences {

    public static void main(String[] args) {
        // ─── STATIC METHOD REFERENCE ──────────────────────
        List<Integer> numbers = List.of(3, 7, 2, 9, 5);
        Optional<Integer> max = numbers.stream()
            .reduce(Integer::max);  // ≡ (a, b) -> Integer.max(a, b)
        System.out.println("Max: " + max.orElse(-1));

        // ─── INSTANCE METHOD REFERENCE (particular object) ──
        List<String> names = List.of("alice", "bob", "charlie");
        List<String> upper = names.stream()
            .map(String::toUpperCase)       // ≡ s -> s.toUpperCase()
            .collect(Collectors.toList());
        System.out.println("Upper: " + upper);

        // ─── INSTANCE METHOD REFERENCE (arbitrary object of a type) ──
        // Already shown above: String::toUpperCase
        // Another example: sorting with Comparator
        List<String> sorted = names.stream()
            .sorted(String::compareToIgnoreCase)  // ≡ (a, b) -> a.compareToIgnoreCase(b)
            .collect(Collectors.toList());
        System.out.println("Sorted: " + sorted);

        // ─── CONSTRUCTOR REFERENCE ─────────────────────────
        List<String> colors = List.of("Red", "Green", "Blue");
        List<String> copy = colors.stream()
            .collect(Collectors.toCollection(ArrayList::new));  // ≡ () -> new ArrayList<>()
        System.out.println("Copied: " + copy);

        // ─── ARRAY CONSTRUCTOR REFERENCE ───────────────────
        String[] array = names.stream()
            .toArray(String[]::new);  // ≡ size -> new String[size]
        System.out.println("Array: " + Arrays.toString(array));

        // ─── COMPARING LAMBDA VS METHOD REFERENCE ──────────
        List<Integer> nums = List.of(5, 2, 8, 1, 9);

        // Lambda form
        nums.stream()
            .sorted((a, b) -> a.compareTo(b))
            .forEach(x -> System.out.print(x + " "));
        System.out.println();

        // Method reference form (cleaner)
        nums.stream()
            .sorted(Integer::compareTo)
            .forEach(System.out::print);
        System.out.println();

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Convert this lambda to method reference:
        //   list.stream().map(s -> s.toLowerCase()).collect(...)
        // EXERCISE 2: Use a constructor reference to create a TreeSet
        //             from a stream: Stream.of("b", "a", "c")
        //             .collect(Collectors.toCollection(...))
        //             Print the result (should be sorted).
        // EXERCISE 3: For each of the 4 kinds of method references,
        //             write your own example (different from above).
    }
}
