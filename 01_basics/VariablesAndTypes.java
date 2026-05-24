/*
 * MODULE 01: BASICS — Variables & Types
 * =======================================
 *
 * Java is statically typed — every variable has a known type at compile time.
 *
 * PRIMITIVE TYPES (stored by value):
 *   byte, short, int, long, float, double, char, boolean
 *
 * REFERENCE TYPES (stored by reference):
 *   String, arrays, objects
 *
 * Java 10+ introduced `var` for local type inference.
 * Java 15+ has Text Blocks (""" """) for multi-line strings.
 */

public class VariablesAndTypes {

    public static void main(String[] args) {
        // ─── PRIMITIVES ───────────────────────────────────────
        int age = 30; // 32-bit integer
        long pop = 8_000_000_000L; // 64-bit (underscores OK)
        double price = 19.99; // 64-bit floating point
        float pi = 3.14159f; // 32-bit (f suffix)
        char grade = 'A'; // single 16-bit Unicode
        boolean isReady = true; // true or false
        byte b = 100; // 8-bit
        short s = 30_000; // 16-bit

        System.out.println("age  = " + age);
        System.out.println("pop  = " + pop);
        System.out.println("price= " + price);
        System.out.println("pi   = " + pi);
        System.out.println("grade= " + grade);
        System.out.println("ready= " + isReady);

        // ─── REFERENCE TYPES ──────────────────────────────────
        String name = "Alice"; // String is a class
        int[] numbers = { 1, 2, 3, 4, 5 }; // array reference

        System.out.println("name = " + name);
        System.out.println("nums = " + java.util.Arrays.toString(numbers));

        // ─── LOCAL VARIABLE TYPE INFERENCE (var) ─────────────
        var message = "Hello, var!"; // inferred as String
        var sum = 42 + 8; // inferred as int
        System.out.println(message + " sum=" + sum);

        // ─── TEXT BLOCKS (Java 15+) ──────────────────────────
        String block = """
            <html>
                <body>
                    <p>Hello, Text Blocks!</p>
                </body>
            </html>
            """;
        System.out.println("Text block:\n" + block);

        // ─── CONSTANTS ───────────────────────────────────────
        final double TAX_RATE = 0.21; // cannot be reassigned
        System.out.println("Tax rate: " + TAX_RATE);

        // ─── EXERCISES ───────────────────────────────────────
        // EXERCISE 1: Declare a long variable called worldPopulation
        //             with value 8 billion (use underscores).
        //             Print it.
        System.out.println("Variables and Types - Exercise 1");
        long w_population = 8_000_000_000L;
        System.out.println("People in the world: " + w_population);
        // EXERCISE 2: Declare a String variable called greeting using `var`,
        //             set it to "Hi there!", and print it.
        System.out.println("Variables and Types - Exercise 2");
        var greeting = "Hi there!";
        System.out.println(greeting);
        // EXERCISE 3: Create a text block with your favorite quote and print it.
        System.out.println("Variables and Types - Exercise 3");
        String multiline = """
                    AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA
                    AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAa
                    AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA
            """;
        System.out.println(multiline);
    }
}
