/*
 * MODULE 08: Advanced — Annotations
 * ===================================
 *
 * ANNOTATION: metadata attached to code (class, method, field, etc.).
 *   - Used by the compiler, frameworks, or runtime via reflection.
 *   - Can have elements (key-value pairs).
 *
 * Built-in: @Override, @SuppressWarnings, @Deprecated, @FunctionalInterface
 *
 * CUSTOM ANNOTATION: defined with @interface.
 *   - @Retention: when the annotation is available
 *     - SOURCE (compile only), CLASS (in .class, not runtime), RUNTIME (accessible via reflection)
 *   - @Target: where it can be applied (METHOD, FIELD, TYPE, etc.)
 */

import java.lang.annotation.*;
import java.lang.reflect.*;

// ─── CUSTOM ANNOTATIONS ──────────────────────────────────

// 1. Runtime-visible annotation for methods
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Loggable {
    String level() default "INFO";
}

// 2. Runtime-visible annotation for classes
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Author {
    String name();
    int    year() default 2026;
}

// 3. Source-only annotation (not available at runtime)
@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.METHOD)
@interface NotProductionReady {
    String reason();
}

// ─── USING OUR ANNOTATIONS ────────────────────────────────
@Author(name = "Student", year = 2026)
class CalculatorService {

    @Loggable(level = "INFO")
    public int add(int a, int b) {
        return a + b;
    }

    @Loggable(level = "DEBUG")
    @NotProductionReady(reason = "Needs overflow handling")
    public int multiply(int a, int b) {
        return a * b;
    }

    @Deprecated  // built-in
    public void oldMethod() {
        System.out.println("This is deprecated.");
    }
}

public class Annotations {
    public static void main(String[] args) throws Exception {
        // ─── READING ANNOTATIONS VIA REFLECTION ───────────
        Class<CalculatorService> clazz = CalculatorService.class;

        // Read class-level annotation
        Author author = clazz.getAnnotation(Author.class);
        if (author != null) {
            System.out.println("Class author: " + author.name()
                + " (" + author.year() + ")");
        }

        // Read method-level annotations
        System.out.println("\nMethod annotations:");
        for (Method method : clazz.getMethods()) {
            Loggable loggable = method.getAnnotation(Loggable.class);
            if (loggable != null) {
                System.out.println("  " + method.getName()
                    + " → level=" + loggable.level());
            }
        }

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Create an annotation @MaxLength(int value)
        //             with RetentionPolicy.RUNTIME, target FIELD.
        //             Apply it to a String field in a class.
        // EXERCISE 2: Write code to read @MaxLength via reflection
        //             and print the field name and max length value.
        // EXERCISE 3: What's the difference between RetentionPolicy.SOURCE
        //             and RetentionPolicy.RUNTIME? Give examples of each.
        //             Answer in a comment.
    }
}
