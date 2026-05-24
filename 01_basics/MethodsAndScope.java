/*
 * MODULE 01: BASICS — Methods & Scope
 * =====================================
 *
 * METHODS: reusable blocks of code. Syntax:
 *   [access] [static] returnType methodName(parameters) { body }
 *
 * SCOPE: variables exist only within the block {} where they are declared.
 *
 * OVERLOADING: multiple methods can share a name if parameter lists differ.
 * VARARGS: a method can accept a variable number of arguments with Type...
 */
public class MethodsAndScope {

    // ─── STATIC METHOD (no instance needed) ────────────────
    static int add(int a, int b) {
        return a + b;
    }

    // ─── OVERLOADING ───────────────────────────────────────
    static double add(double a, double b) {
        return a + b;
    }

    // ─── VARARGS ───────────────────────────────────────────
    static int sumAll(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    // ─── METHOD THAT RETURNS NOTHING ──────────────────────
    static void greet(String name) {
        // name is a parameter — scoped to this method
        String localMessage = "Hello, " + name + "!"; // local variable
        System.out.println(localMessage);
    }

    static double multiply(int a, int b) {
        System.out.println("Calling first overload");
        return a * b;
    }

    static double multiply(double a, double b) {
        System.out.println("Calling second overload");
        return a * b;
    }

    static String concat(String sep, String... elems) {
        String out = "";
        for (String a : elems) {
            out += a;
            out += sep;
        }
        return out;
    }

    public static void main(String[] args) {
        // Calling static methods
        System.out.println("add(3, 5)       = " + add(3, 5));
        System.out.println("add(3.5, 2.1)   = " + add(3.5, 2.1)); // overloaded
        System.out.println("sumAll(1,2,3,4) = " + sumAll(1, 2, 3, 4));
        greet("Alice");

        // ─── SCOPE DEMO ────────────────────────────────────
        int outer = 10; // exists until end of main()
        if (outer > 0) {
            int inner = 20; // only exists inside this if block
            System.out.println("outer=" + outer + ", inner=" + inner);
        }
        // int x = inner; // COMPILE ERROR: inner is out of scope
        // System.out.println(inner); // COMPILE ERROR

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Write an overloaded method `multiply` that works for
        //             (int, int) and (double, double). Call both.
        multiply(2, 3);
        multiply(2.2, 3.3);
        // EXERCISE 2: Write a varargs method `concat` that joins any number
        //             of strings with a separator. Call: concat("-", "a","b","c")
        System.out.println(concat("/", "a", "b", "c"));
        // EXERCISE 3: Why does System.out.println(inner) fail above?
        //             Answer in a comment.
        //It does not fail
    }
}
