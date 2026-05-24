/*
 * MODULE 04: Generics & Collections — Optional
 * ==============================================
 *
 * Optional<T>: a container that may or may not hold a value.
 *   - Explicit alternative to null.
 *   - Forces the caller to think about the absent case.
 *   - NOT a field type — use it for return values.
 *
 * Common methods: of, ofNullable, empty, isPresent, ifPresent, orElse,
 *                 orElseGet, orElseThrow, map, flatMap, filter
 */

import java.util.Optional;

class OptionalDemo {

    // ─── RETURNING OPTIONAL ────────────────────────────────
    static Optional<String> findUserById(int id) {
        // Simulate a lookup
        if (id == 1) {
            return Optional.of("Alice");
        } else if (id == 2) {
            return Optional.of("Bob");
        }
        return Optional.empty();  // no user found
    }

    static Optional<String> nicknameOf(String name) {
        if (name == null || name.isBlank()) {
            return Optional.empty();
        }
        return Optional.of("Nick_" + name.toLowerCase());
    }

    public static void main(String[] args) {
        // ─── CREATING OPTIONALS ────────────────────────────
        Optional<String> present = Optional.of("value");           // must be non-null
        Optional<String> empty   = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);     // safe for null

        // ─── CONSUMING ─────────────────────────────────────
        // Traditional null-check replacement
        Optional<String> user = findUserById(1);
        if (user.isPresent()) {
            System.out.println("Found: " + user.get());
        }

        // Functional style
        findUserById(2).ifPresent(u -> System.out.println("Found: " + u));
        findUserById(99).ifPresent(u -> System.out.println("Found: " + u));  // won't print

        // ─── DEFAULTS ──────────────────────────────────────
        String name1 = findUserById(1).orElse("DefaultUser");
        String name2 = findUserById(99).orElse("DefaultUser");
        System.out.println("name1 = " + name1);
        System.out.println("name2 = " + name2);

        // orElseGet — lazy supplier (better performance)
        String name3 = findUserById(99).orElseGet(() -> "Generated_" + System.currentTimeMillis());
        System.out.println("name3 = " + name3);

        // ─── THROW IF ABSENT ──────────────────────────────
        try {
            findUserById(99).orElseThrow(() -> new RuntimeException("User not found!"));
        } catch (RuntimeException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // ─── MAPPING ───────────────────────────────────────
        Optional<String> nick = findUserById(1)
            .flatMap(OptionalDemo::nicknameOf);  // flatMap avoids Optional<Optional<>>
        nick.ifPresent(n -> System.out.println("Nickname: " + n));

        // ─── CHAINING ──────────────────────────────────────
        String result = findUserById(2)
            .filter(u -> u.startsWith("B"))
            .map(String::toUpperCase)
            .orElse("NO MATCH");
        System.out.println("Chained result: " + result);

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Write a method findProduct(int id) that returns
        //             Optional<String>. Return "Laptop" for id=101, "Phone" for id=102,
        //             empty otherwise.
        //             Call it with 101 and 999, printing orElse("Not found").
        // EXERCISE 2: Chain: optional.map(...).filter(...).orElseThrow(...).
        //             Create an Optional<String> of "HELLO", map to lowercase,
        //             filter for length > 3, and orElseThrow.
        // EXERCISE 3: Why shouldn't Optional be used as a field type or method parameter?
        //             Answer in a comment.
    }
}
