/*
 * MODULE 08: Advanced — Reflection
 * ==================================
 *
 * REFLECTION: examine and interact with classes at runtime.
 *   - Classes: Class.forName(), obj.getClass()
 *   - Methods: getDeclaredMethods(), invoke()
 *   - Fields:  getDeclaredFields(), setAccessible(), get(), set()
 *
 * WARNING: Reflection breaks encapsulation, is slow, and bypasses compile-time checks.
 *          Use it only for frameworks, testing, and tooling — NOT regular business code.
 */

import java.lang.reflect.*;

public class Reflection {

    public static void main(String[] args) throws Exception {
        // ─── GETTING A CLASS OBJECT ───────────────────────
        // 3 ways:
        Class<?> c1 = Class.forName("java.lang.String");
        Class<?> c2 = "hello".getClass();
        Class<?> c3 = String.class;

        System.out.println("All three refer to: " + c1.getName());

        // ─── EXAMINING CLASS INFO ─────────────────────────
        Class<?> clazz = PersonRef.class;
        System.out.println("\nClass: " + clazz.getName());
        System.out.println("  Superclass: " + clazz.getSuperclass().getSimpleName());
        System.out.println("  Modifiers:  " + Modifier.toString(clazz.getModifiers()));

        // ─── FIELDS ───────────────────────────────────────
        System.out.println("\n  Fields:");
        for (Field field : clazz.getDeclaredFields()) {
            System.out.println("    " + Modifier.toString(field.getModifiers())
                + " " + field.getType().getSimpleName()
                + " " + field.getName());
        }

        // ─── METHODS ──────────────────────────────────────
        System.out.println("\n  Methods:");
        for (Method method : clazz.getDeclaredMethods()) {
            System.out.println("    " + method.getName()
                + "(" + String.join(", ",
                    java.util.Arrays.stream(method.getParameterTypes())
                        .map(Class::getSimpleName).toArray(String[]::new))
                + ") → " + method.getReturnType().getSimpleName());
        }

        // ─── CONSTRUCTORS ─────────────────────────────────
        System.out.println("\n  Constructors:");
        for (Constructor<?> ctor : clazz.getDeclaredConstructors()) {
            System.out.println("    " + ctor);
        }

        // ─── INVOKING METHODS VIA REFLECTION ──────────────
        PersonRef person = new PersonRef("Alice", 30);
        Method greetMethod = clazz.getMethod("greet");
        String greeting = (String) greetMethod.invoke(person);
        System.out.println("\nReflection invoke: " + greeting);

        // Access private field
        Field nameField = clazz.getDeclaredField("name");
        nameField.setAccessible(true);  // bypass private
        String name = (String) nameField.get(person);
        System.out.println("Private field via reflection: " + name);

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Use reflection to list all methods of ArrayList
        //             that start with "add". Print their names.
        // EXERCISE 2: Create an instance of StringBuilder via reflection
        //             (Class.forName + getDeclaredConstructor + newInstance)
        //             and call append("Hello") via reflection.
        // EXERCISE 3: Why is reflection considered dangerous?
        //             When is it acceptable to use it?
        //             Answer in a comment.
    }
}

// Helper class for reflection demo
class PersonRef {
    private String name;
    private int age;

    public PersonRef(String name, int age) {
        this.name = name;
        this.age  = age;
    }

    public String greet() {
        return "Hi, I'm " + name + " and I'm " + age;
    }

    @Override
    public String toString() {
        return "PersonRef{" + name + ", " + age + "}";
    }
}
