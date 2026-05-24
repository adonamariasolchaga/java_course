/*
 * MODULE 08: Advanced — Performance Tips
 * ========================================
 *
 * Key performance patterns in Java:
 *
 * 1. StringBuilder instead of String concatenation in loops
 * 2. Try-with-resources for proper resource cleanup
 * 3. Lazy initialization
 * 4. Use primitives where possible
 * 5. Prefer ArrayList over LinkedList for random access
 * 6. Be mindful of autoboxing in hot paths
 * 7. Use String::isEmpty vs length() == 0
 */

import java.util.*;
import java.util.stream.IntStream;

public class Performance {

    public static void main(String[] args) {
        // ─── STRING BUILDER ────────────────────────────────
        // BAD:  String s = ""; for (...) { s += item; }  // O(n²)
        // GOOD:
        String[] words = {"Java", "is", "fast", "with", "StringBuilder"};
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(w).append(" ");
        }
        System.out.println("Built: '" + sb.toString().trim() + "'");

        // ─── TRY-WITH-RESOURCES ───────────────────────────
        // Ensures resources are closed even if exceptions occur.
        // Any AutoCloseable class.
        try (Scanner scanner = new Scanner("Hello\nWorld")) {
            while (scanner.hasNextLine()) {
                System.out.println("  Line: " + scanner.nextLine());
            }
        }  // scanner auto-closed

        // ─── LAZY INITIALIZATION ───────────────────────────
        // Only compute when needed, cache result.
        LazyValue heavy = new LazyValue();
        System.out.println("  Lazy (first call): " + heavy.get());
        System.out.println("  Lazy (cached):     " + heavy.get());

        // ─── AUTOBOXING OVERHEAD ──────────────────────────
        // BAD: Integer sum = 0; for (int i = 0; i < 1_000_000; i++) sum += i;
        // Each += creates a new Integer (autoboxing/unboxing overhead).
        // GOOD:
        int primitiveSum = IntStream.rangeClosed(1, 1000).sum();
        System.out.println("  Primitive sum (no boxing): " + primitiveSum);

        // ─── COMPARING STRINGS ─────────────────────────────
        String a = "hello";
        String b = "hello";
        String c = new String("hello");

        System.out.println("  a == b:         " + (a == b));       // true (interned)
        System.out.println("  a == c:         " + (a == c));       // false (different objects)
        System.out.println("  a.equals(c):    " + a.equals(c));    // true (correct)

        // ─── ARRAY VS ARRAYLIST ───────────────────────────
        // Arrays are faster than ArrayList for primitive types.
        int[] array = new int[1000];
        long start = System.nanoTime();
        for (int i = 0; i < array.length; i++) array[i] = i;
        long arrayTime = System.nanoTime() - start;

        List<Integer> list = new ArrayList<>(1000);
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) list.add(i);
        long listTime = System.nanoTime() - start;

        System.out.println("  int[] time:    " + arrayTime + " ns");
        System.out.println("  ArrayList time:" + listTime + " ns (with boxing)");

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Write a benchmark comparing:
        //   String concat vs StringBuilder for building a string of 10,000 "a"s.
        //   Which is faster? By how much?
        // EXERCISE 2: Research and explain what "false sharing" is
        //             in the context of multi-threaded performance.
        //             Answer in a comment.
        // EXERCISE 3: What does -Xmx, -Xms JVM flags control?
        //             Answer in a comment.
    }
}

// ─── LAZY INITIALIZATION PATTERN ──────────────────────────
class LazyValue {
    private String cachedValue = null;

    public String get() {
        if (cachedValue == null) {
            // Simulate expensive computation
            cachedValue = "Expensive computation result (computed once)";
        }
        return cachedValue;
    }
}
