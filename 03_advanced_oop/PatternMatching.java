/*
 * MODULE 03: Advanced OOP — Pattern Matching for switch (Java 17 → 21)
 * ======================================================================
 *
 * Modern Java lets you match, destructure, and guard in switch statements/expressions.
 *
 * KEY FEATURES:
 *   - Type patterns: case Integer i -> ...
 *   - Guarded patterns: case String s when s.length() > 0 -> ...
 *   - Record patterns (Java 21): case Point(int x, int y) -> ...
 *   - null case: case null -> ...
 *   - Exhaustiveness: compiler checks all cases are covered (sealed + switch)
 */

import java.util.List;

record Point3D(int x, int y, int z) {}

// Sealed hierarchy for exhaustive matching
sealed interface AnimalS permits DogS, CatS, FishS {}
record DogS(String name) implements AnimalS {}
record CatS(String name) implements AnimalS {}
record FishS(String name) implements AnimalS {}

public class PatternMatching {

    // ─── PATTERN MATCHING SWITCH — returns a description ───
    static String describe(Object obj) {
        return switch (obj) {
            case null                          -> "null";
            case Integer i                     -> "Integer: " + i;
            case String s when s.length() > 0  -> "Non-empty String: \"" + s + "\"";
            case String s                      -> "Empty String";
            case Point3D(int x, int y, int z)  -> "Point3D(" + x + ", " + y + ", " + z + ")";
            case List<?> l when !l.isEmpty()   -> "List with " + l.size() + " elements";
            case List<?> l                     -> "Empty list";
            default                            -> "Other: " + obj.getClass().getSimpleName();
        };
    }

    // ─── EXHAUSTIVE SWITCH WITH SEALED TYPES ──────────────
    static String animalSound(AnimalS animal) {
        return switch (animal) {
            case DogS(String name) -> name + " barks";
            case CatS(String name) -> name + " meows";
            case FishS(String name)-> name + " glub glub";
            // no default needed — sealed hierarchy is exhaustive
        };
    }

    public static void main(String[] args) {
        // ─── TEST describe() ───────────────────────────────
        System.out.println(describe(null));
        System.out.println(describe(42));
        System.out.println(describe("Hello"));
        System.out.println(describe(""));
        System.out.println(describe(new Point3D(1, 2, 3)));
        System.out.println(describe(List.of(1, 2, 3)));
        System.out.println(describe(List.of()));
        System.out.println(describe(3.14));

        // ─── TEST SEALED EXHAUSTIVE ────────────────────────
        AnimalS dog = new DogS("Rex");
        AnimalS cat = new CatS("Mittens");
        AnimalS fish = new FishS("Nemo");

        System.out.println(animalSound(dog));
        System.out.println(animalSound(cat));
        System.out.println(animalSound(fish));

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Add a new case to describe() for Double values
        //             (format: "Double: X.X").
        // EXERCISE 2: Create a record `PairR(A a, B b)` (generic record).
        //             Add a case in describe() for PairR that prints both values.
        // EXERCISE 3: Add a new sealed subclass `BirdS` to AnimalS.
        //             What happens to the switch? Fix it.
        //             Answer in a comment what the compile error tells you.
    }
}
