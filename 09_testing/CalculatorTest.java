/*
 * MODULE 09: Testing — CalculatorTest (JUnit 5 style with manual runner)
 * ========================================================================
 *
 * This module demonstrates unit testing concepts.
 *
 * To run with JUnit 5 (if you have the jar):
 *   javac -cp .:junit-platform-console-standalone.jar CalculatorTest.java
 *   java -cp .:junit-platform-console-standalone.jar org.junit.platform.console.ConsoleLauncher
 *       --select-class CalculatorTest
 *
 * To run WITHOUT JUnit (standalone verification):
 *   java CalculatorTest
 *
 * The exercises focus on understanding test structure:
 *   - Arrange (set up inputs)
 *   - Act    (call the method)
 *   - Assert (verify the result)
 */

// Simple calculator class to test
class Calculator {
    public int add(int a, int b) { return a + b; }
    public int subtract(int a, int b) { return a - b; }
    public int multiply(int a, int b) { return a * b; }
    public int divide(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("Cannot divide by zero");
        return a / b;
    }
    public boolean isEven(int n) { return n % 2 == 0; }
}

// Standalone test runner (no JUnit dependency)
public class CalculatorTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== Calculator Tests ===\n");

        testAddition();
        testSubtraction();
        testMultiplication();
        testDivision();
        testDivisionByZero();
        testIsEven();

        System.out.println("\n=== Results: " + passed + " passed, " + failed + " failed ===");
        if (failed > 0) {
            System.exit(1);
        }
    }

    // ─── TEST METHODS ────────────────────────────────────
    static void testAddition() {
        Calculator calc = new Calculator();         // Arrange
        int result = calc.add(2, 3);                // Act
        assertEqual(5, result, "add(2, 3) == 5");   // Assert
    }

    static void testSubtraction() {
        Calculator calc = new Calculator();
        int result = calc.subtract(10, 4);
        assertEqual(6, result, "subtract(10, 4) == 6");
    }

    static void testMultiplication() {
        Calculator calc = new Calculator();
        int result = calc.multiply(6, 7);
        assertEqual(42, result, "multiply(6, 7) == 42");
    }

    static void testDivision() {
        Calculator calc = new Calculator();
        int result = calc.divide(10, 3);
        assertEqual(3, result, "divide(10, 3) == 3");
    }

    static void testDivisionByZero() {
        Calculator calc = new Calculator();
        try {
            calc.divide(10, 0);
            fail("divide(10, 0) should throw IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            pass("divide by zero throws correct exception");
        }
    }

    static void testIsEven() {
        Calculator calc = new Calculator();
        assertEqual(true,  calc.isEven(4), "isEven(4) == true");
        assertEqual(false, calc.isEven(7), "isEven(7) == false");
    }

    // ─── ASSERTION HELPERS ───────────────────────────────
    static void assertEqual(Object expected, Object actual, String description) {
        if (expected.equals(actual)) {
            pass(description);
        } else {
            fail(description + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }

    static void pass(String desc) {
        System.out.println("  PASS: " + desc);
        passed++;
    }

    static void fail(String desc) {
        System.out.println("  FAIL: " + desc);
        failed++;
    }

    // ─── EXERCISES ─────────────────────────────────────────
    // EXERCISE 1: Add a test for Calculator.modulo(int, int) method.
    //             First add the method, then write the test.
    // EXERCISE 2: Write a parameterized test pattern — test add() with
    //             multiple input pairs: (1,1→2), (0,0→0), (-1,1→0), (-1,-1→-2).
    //             Use a loop and the assertEqual helper.
    // EXERCISE 3: Research: What are the benefits of JUnit over this manual approach?
    //             (assertions, annotations, parameterized tests, test runners)
    //             Answer in a comment.
}
