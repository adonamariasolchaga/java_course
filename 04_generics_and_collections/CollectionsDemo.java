/*
 * MODULE 04: Generics & Collections — Collections Framework
 * ===========================================================
 *
 * Core interfaces: Collection → List, Set, Queue
 *                  Map (separate hierarchy)
 *
 * Implementations you should know:
 *   List:    ArrayList (fast random access), LinkedList (fast insert/delete)
 *   Set:     HashSet (no order), LinkedHashSet (insertion order), TreeSet (sorted)
 *   Queue:   LinkedList, ArrayDeque, PriorityQueue
 *   Map:     HashMap, LinkedHashMap, TreeMap
 *
 * Java 9+: List.of(), Set.of(), Map.of() — immutable collections.
 */

import java.util.*;

public class CollectionsDemo {
    public static void main(String[] args) {
        // ─── LIST ──────────────────────────────────────────
        System.out.println("=== LIST ===");
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Banana");  // duplicates allowed
        System.out.println("fruits = " + fruits);
        System.out.println("  get(0) = " + fruits.get(0));
        System.out.println("  indexOf Banana = " + fruits.indexOf("Banana"));

        // Immutable list (Java 9+)
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);
        // numbers.add(60);  // UnsupportedOperationException — immutable

        // ─── SET ───────────────────────────────────────────
        System.out.println("\n=== SET ===");
        Set<String> uniqueNames = new HashSet<>();
        uniqueNames.add("Alice");
        uniqueNames.add("Bob");
        uniqueNames.add("Alice");  // ignored — already present
        System.out.println("HashSet = " + uniqueNames);  // no guaranteed order

        Set<String> sortedNames = new TreeSet<>();
        sortedNames.add("Charlie");
        sortedNames.add("Alice");
        sortedNames.add("Bob");
        System.out.println("TreeSet = " + sortedNames);  // alphabetical order

        // ─── MAP ───────────────────────────────────────────
        System.out.println("\n=== MAP ===");
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Alice", 30);
        ages.put("Bob", 25);
        ages.put("Charlie", 35);
        System.out.println("ages = " + ages);
        System.out.println("  Alice's age = " + ages.get("Alice"));
        System.out.println("  containsKey David = " + ages.containsKey("David"));

        // Iterate over map
        System.out.println("\n  Iterating:");
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println("    " + entry.getKey() + " → " + entry.getValue());
        }

        // Immutable map (Java 9+)
        Map<String, Integer> constants = Map.of("PI", 314, "E", 271);
        System.out.println("  constants = " + constants);

        // ─── QUEUE / DEQUE ─────────────────────────────────
        System.out.println("\n=== QUEUE ===");
        Queue<String> queue = new LinkedList<>();
        queue.offer("First");    // add to tail
        queue.offer("Second");
        queue.offer("Third");
        System.out.println("queue = " + queue);
        System.out.println("  poll() = " + queue.poll());   // remove from head
        System.out.println("  after poll = " + queue);
        System.out.println("  peek() = " + queue.peek());   // view head

        // ─── STACK (use ArrayDeque) ────────────────────────
        Deque<String> stack = new ArrayDeque<>();
        stack.push("Bottom");
        stack.push("Middle");
        stack.push("Top");
        System.out.println("\nstack = " + stack);
        System.out.println("  pop() = " + stack.pop());

        // ─── SORTING & SEARCHING ───────────────────────────
        List<Integer> unsorted = new ArrayList<>(List.of(5, 3, 8, 1, 9));
        Collections.sort(unsorted);
        System.out.println("\nsorted = " + unsorted);
        int idx = Collections.binarySearch(unsorted, 8);
        System.out.println("  binary search for 8 → index " + idx);

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Create a TreeMap<String, Integer> of student grades.
        //             Add entries: "Alice"=85, "Bob"=92, "Charlie"=78.
        //             Print all entries in alphabetical order.
        // EXERCISE 2: Given List.of(3, 7, 3, -1, 2, 3, 7, 0),
        //             use a Set to find unique values.
        //             Print them.
        // EXERCISE 3: What's the difference between ArrayList and LinkedList?
        //             When would you use each?
        //             Answer in a comment.
    }
}
