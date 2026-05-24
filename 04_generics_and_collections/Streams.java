/*
 * MODULE 04: Generics & Collections — Streams API (Java 8+)
 * ============================================================
 *
 * STREAM: a sequence of elements that supports functional-style operations.
 *
 * PIPELINE: source → zero or more intermediate ops → terminal op
 *
 * Intermediate ops (lazy):  filter, map, flatMap, distinct, sorted, peek, limit, skip
 * Terminal ops (eager):     forEach, collect, toList, reduce, count, anyMatch, findFirst
 *
 * Java 16+: stream.toList() — shorthand for .collect(Collectors.toList())
 */

import java.util.*;
import java.util.stream.*;

public class Streams {
    public static void main(String[] args) {
        // ─── CREATING STREAMS ──────────────────────────────
        List<String> names = List.of("Alice", "Bob", "Charlie", "Diana", "Edward");

        // ─── FILTER + MAP + COLLECT ────────────────────────
        List<String> longNames = names.stream()
            .filter(name -> name.length() > 4)      // keep names > 4 chars
            .map(String::toUpperCase)               // transform to uppercase
            .collect(Collectors.toList());           // collect to list
        System.out.println("Long names upper: " + longNames);

        // ─── STREAM.TO_LIST() (Java 16+) ───────────────────
        List<Integer> lengths = names.stream()
            .map(String::length)
            .sorted()
            .toList();  // shorter than .collect(Collectors.toList())
        System.out.println("Name lengths sorted: " + lengths);

        // ─── REDUCE ────────────────────────────────────────
        int totalChars = names.stream()
            .map(String::length)
            .reduce(0, Integer::sum);
        System.out.println("Total characters: " + totalChars);

        // ─── FLATMAP ───────────────────────────────────────
        List<List<Integer>> nested = List.of(
            List.of(1, 2), List.of(3, 4, 5), List.of(6)
        );
        List<Integer> flat = nested.stream()
            .flatMap(Collection::stream)
            .collect(Collectors.toList());
        System.out.println("Flattened: " + flat);

        // ─── GROUPING ──────────────────────────────────────
        List<String> words = List.of(
            "apple", "banana", "apricot", "blueberry", "cherry", "avocado"
        );
        Map<Character, List<String>> byFirstLetter = words.stream()
            .collect(Collectors.groupingBy(w -> w.charAt(0)));
        System.out.println("Grouped by first letter: " + byFirstLetter);

        // ─── PARTITIONING ──────────────────────────────────
        Map<Boolean, List<String>> partitioned = words.stream()
            .collect(Collectors.partitioningBy(w -> w.length() > 5));
        System.out.println("Long (>5): " + partitioned.get(true));
        System.out.println("Short (≤5): " + partitioned.get(false));

        // ─── PRIMITIVE STREAMS ──────────────────────────────
        int[] nums = {4, 1, 7, 3, 9, 2};
        int sum = Arrays.stream(nums).sum();
        double avg = Arrays.stream(nums).average().orElse(0);
        int max = Arrays.stream(nums).max().orElseThrow();
        System.out.println("\nPrimitive stream: sum=" + sum + " avg=" + avg + " max=" + max);

        // ─── INFINITE STREAMS ───────────────────────────────
        List<Integer> firstTenEvens = Stream.iterate(0, n -> n + 2)
            .limit(10)
            .collect(Collectors.toList());
        System.out.println("First 10 evens: " + firstTenEvens);

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Given List<Integer> scores = List.of(55, 82, 91, 47, 73, 68);
        //             Use streams to:
        //             - Filter passing scores (>= 60)
        //             - Sort them descending
        //             - Collect to list
        //             Print the result.
        // EXERCISE 2: From a list of strings, find the longest string
        //             using reduce(). Print it.
        // EXERCISE 3: Use flatMap to split sentences into words:
        //             List<String> sentences = List.of(
        //                 "Hello world", "Java streams are powerful"
        //             );
        //             Result should be: ["Hello", "world", "Java", "streams", ...]
    }
}
