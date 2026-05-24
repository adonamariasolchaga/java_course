# Java Learning Guide — From Basics to Advanced

A hands-on, exercise-driven guide to learning **Java 21** (OpenJDK 21). Each file is a self-contained lesson with explanations, runnable examples, and TODO exercises to complete on your own.

---

## Prerequisites

```bash
java --version
# openjdk 21.0.10 2026-01-20 (or any Java 21+)
```

## Quick Start

```bash
# 1. Compile and run everything (29 files)
./build_and_run.sh

# 2. Or run a single lesson
cd 01_basics
javac HelloWorld.java && java HelloWorld
```

## Project Structure

```
learn_java/
├── build_and_run.sh               # Compile + run all exercises
│
├── 01_basics/                     ★ START HERE
│   ├── HelloWorld.java            # Compilation, main(), System.out.println
│   ├── VariablesAndTypes.java     # Primitives, var, String, text blocks
│   ├── ControlFlow.java           # if/else, loops, switch (pattern matching)
│   └── MethodsAndScope.java       # Methods, overloading, varargs, scope
│
├── 02_oop/
│   ├── ClassesAndObjects.java     # Constructors, this, encapsulation
│   ├── InheritanceAndPolymorphism.java  # extends, super, @Override, instanceof
│   ├── AbstractClasses.java       # abstract, template method pattern
│   └── Interfaces.java            # default, static, @FunctionalInterface
│
├── 03_advanced_oop/
│   ├── Records.java               # Immutable data carriers (Java 16+)
│   ├── SealedClasses.java         # Restricted inheritance (Java 17+)
│   ├── EnumTypes.java             # Enums with fields, methods, interfaces
│   └── PatternMatching.java       # Pattern matching for switch, record patterns
│
├── 04_generics_and_collections/
│   ├── Generics.java              # Type parameters, bounds, wildcards
│   ├── CollectionsDemo.java       # List, Set, Map, Queue, sorting
│   ├── Streams.java               # map, filter, reduce, flatMap, grouping
│   └── OptionalDemo.java          # Optional, orElse, orElseThrow, chaining
│
├── 05_exceptions_and_io/
│   ├── Exceptions.java            # try/catch/finally, try-with-resources
│   ├── FileIO.java                # NIO.2: Files.read/writeString, Path
│   └── Serialization.java         # Serializable, transient, serialVersionUID
│
├── 06_concurrency/
│   ├── ThreadsAndRunnables.java   # Thread, Runnable, daemon threads
│   ├── Synchronization.java       # synchronized, ReentrantLock, AtomicInteger
│   ├── ExecutorsAndFutures.java   # Thread pools, CompletableFuture
│   └── VirtualThreads.java        # Lightweight virtual threads (Java 21)
│
├── 07_functional/
│   ├── Lambdas.java               # Lambda syntax, functional interfaces
│   └── MethodReferences.java      # 4 kinds of method references
│
├── 08_advanced/
│   ├── Annotations.java           # Custom @interface, @Retention, @Target
│   ├── Reflection.java            # Class.forName, invoke, field access
│   └── Performance.java           # StringBuilder, autoboxing, lazy init
│
└── 09_testing/
    └── CalculatorTest.java        # Unit test structure (standalone runner)
```

Within each module, study the files **top-to-bottom** as listed — each file builds on concepts from the previous one.

## How Each Lesson Works

Every `.java` file follows the same structure:

```java
/* TOP: Explanation of the concept */
class Lesson {
    public static void main(String[] args) {
        // MIDDLE: Working code examples you can run
        System.out.println("Prints output you can compare");

        // BOTTOM: TODO exercises for you to solve
        // EXERCISE 1: Modify this code to...
        // EXERCISE 2: Create a new method that...
        // EXERCISE 3: Answer this conceptual question in a comment...
    }
}
```

Each file is self-contained, compiles, and runs independently.

## Learning Path

| Module | Study Order (top → bottom) | Topics Covered |
|--------|---------------------------|----------------|
| 01 Basics | 1. HelloWorld → 2. VariablesAndTypes → 3. ControlFlow → 4. MethodsAndScope | Compilation, types, control flow, methods & scope |
| 02 OOP | 1. ClassesAndObjects → 2. InheritanceAndPolymorphism → 3. AbstractClasses → 4. Interfaces | Encapsulation, inheritance, polymorphism, contracts |
| 03 Advanced OOP | 1. Records → 2. SealedClasses → 3. EnumTypes → 4. PatternMatching | Immutable data, restricted hierarchies, enums, pattern matching |
| 04 Generics & Coll. | 1. Generics → 2. CollectionsDemo → 3. Streams → 4. OptionalDemo | Type parameters, collections framework, streams, optionals |
| 05 Exceptions & I/O | 1. Exceptions → 2. FileIO → 3. Serialization | Error handling, file I/O, object serialization |
| 06 Concurrency | 1. ThreadsAndRunnables → 2. Synchronization → 3. ExecutorsAndFutures → 4. VirtualThreads | Thread basics, synchronization, thread pools, virtual threads |
| 07 Functional | 1. Lambdas → 2. MethodReferences | Lambda syntax, functional interfaces, method references |
| 08 Advanced | 1. Annotations → 2. Reflection → 3. Performance | Custom annotations, runtime inspection, performance tips |
| 09 Testing | 1. CalculatorTest | Unit test structure and assertions |

**Total:** ~12-18 hours of study

## How to Complete the Exercises

Each file ends with 2-3 **TODO exercises** marked `// EXERCISE N:`. To solve them:

1. **Knowledge exercises** — read a comment and write your answer below it
2. **Code exercises** — write the requested code in `main()` or add a new method
3. **Verification** — run `java ClassName` and check the output matches the expected behavior

There are no automated tests for the exercises — the goal is to experiment manually. If the code compiles and produces the expected output, you've solved it.

## Building and Running

### All at once

```bash
./build_and_run.sh
```

This compiles and executes every file sequentially. If any file fails, the script continues with the next one and prints a summary at the end.

### Single file

```bash
cd 04_generics_and_collections
javac --enable-preview --release 21 Streams.java
java --enable-preview Streams
```

Note: some files use Java 21 preview features (pattern matching, record patterns). The `--enable-preview` flag is required for those.

## Key Features Demonstrated

- **Java 21**: Virtual threads, pattern matching for switch, record patterns, sealed classes
- **Java 17+**: Sealed classes, pattern matching
- **Java 16+**: Records, `stream.toList()`, `instanceof` pattern matching
- **Java 14+**: Switch expressions, helpful `NullPointerException`
- **Java 11+**: `Files.readString()`, `Files.writeString()`, HTTP Client
- **Java 8+**: Lambdas, method references, Streams, Optional, `CompletableFuture`, default methods

## Tips for Learning

1. **Type the code yourself** — don't copy-paste. Muscle memory matters.
2. **Break the code** — comment out lines, change values, see what errors you get.
3. **Complete the exercises** before moving to the next module.
4. **Use the Java documentation**: https://docs.oracle.com/en/java/javase/21/
5. **Run the build script** after any changes to verify nothing is broken.


## License

This project is for educational purposes. Free to use, modify, and share.
