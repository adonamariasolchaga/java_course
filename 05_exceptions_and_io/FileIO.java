/*
 * MODULE 05: Exceptions & I/O — File I/O
 * ========================================
 *
 * Modern Java file I/O uses java.nio.file (NIO.2):
 *   - Path, Files, Paths
 *   - readString / writeString (Java 11+) — simplest for text
 *   - BufferedReader / BufferedWriter for large files
 *   - Files.walk / Files.find for directory traversal
 */

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class FileIO {

    public static void main(String[] args) throws IOException {
        // Use a temp directory for examples
        Path tempDir = Files.createTempDirectory("java_io_demo_");
        Path file    = tempDir.resolve("demo.txt");

        try {
            // ─── WRITING TEXT (Java 11+) ───────────────────
            String content = """
                Line 1: Hello, File I/O!
                Line 2: This is written with Files.writeString.
                Line 3: Java makes it simple.
                """;
            Files.writeString(file, content);
            System.out.println("Written to: " + file);

            // ─── READING TEXT (Java 11+) ───────────────────
            String read = Files.readString(file);
            System.out.println("\n--- Read content ---");
            System.out.println(read);

            // ─── READING ALL LINES ─────────────────────────
            List<String> lines = Files.readAllLines(file);
            System.out.println("--- As lines ---");
            for (int i = 0; i < lines.size(); i++) {
                System.out.println("  [" + i + "] " + lines.get(i));
            }

            // ─── WRITING LIST OF LINES ─────────────────────
            Path outFile = tempDir.resolve("output.txt");
            Files.write(outFile, List.of("Alpha", "Beta", "Gamma"));
            System.out.println("\nWrote lines to: " + outFile);
            System.out.println("Read back: " + Files.readString(outFile));

            // ─── FILE ATTRIBUTES ───────────────────────────
            long size = Files.size(file);
            boolean exists = Files.exists(file);
            System.out.println("\nFile size: " + size + " bytes, exists: " + exists);

            // ─── DIRECTORY LISTING ─────────────────────────
            System.out.println("\n--- Temp directory contents ---");
            try (var stream = Files.list(tempDir)) {
                stream.forEach(p -> System.out.println("  " + p.getFileName()));
            }

        } finally {
            // Cleanup
            try (var walk = Files.walk(tempDir)) {
                walk.sorted(java.util.Comparator.reverseOrder())
                    .forEach(p -> { try { Files.deleteIfExists(p); } catch (IOException ignored) {} });
            }
            System.out.println("\nCleaned up temp directory.");
        }

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Write a String[] of 3 names to a temp file using Files.write(),
        //             then read it back and print the lines.
        // EXERCISE 2: Use Files.walk() to list all .java files in the 01_basics
        //             directory (relative path: "../01_basics").
        //             Print each filename.
        // EXERCISE 3: Create a backup of a file using Files.copy().
        //             Copy output.txt to output_backup.txt and verify it exists.
    }
}
