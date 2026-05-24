/*
 * MODULE 06: Concurrency — Virtual Threads (Java 21+)
 * =====================================================
 *
 * VIRTUAL THREADS: lightweight threads provided by the JDK (not the OS).
 *   - Managed by the JVM, millions can run concurrently.
 *   - Perfect for I/O-bound tasks.
 *   - Created via: Thread.startVirtualThread(Runnable)
 *                  Executors.newVirtualThreadPerTaskExecutor()
 *
 * StructuredTaskScope (Java 21 preview): structure concurrency.
 *   - Subtasks are scoped to a block; if one fails, others are cancelled.
 */

import java.util.concurrent.*;

public class VirtualThreads {

    public static void main(String[] args) throws Exception {
        System.out.println("=== Platform Threads ===");
        platformThreads();

        System.out.println("\n=== Virtual Threads ===");
        virtualThreads();

        System.out.println("\n=== Virtual Thread Executor ===");
        virtualExecutor();

        System.out.println("\n=== Many Virtual Threads (100k) ===");
        manyVirtualThreads();

        System.out.println("\nAll virtual thread demos completed.");
    }

    static void platformThreads() {
        Thread platform = new Thread(() ->
            System.out.println("  Platform thread: " + Thread.currentThread())
        );
        platform.start();
        try {
            platform.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static void virtualThreads() throws Exception {
        // Way 1: Thread.startVirtualThread()
        Thread vt = Thread.startVirtualThread(() ->
            System.out.println("  Virtual thread 1: " + Thread.currentThread())
        );

        // Way 2: Thread.ofVirtual().start()
        Thread vt2 = Thread.ofVirtual()
            .name("my-virtual-thread")
            .unstarted(() ->
                System.out.println("  Virtual thread 2: " + Thread.currentThread())
            );
        vt2.start();

        vt.join();
        vt2.join();
    }

    static void virtualExecutor() throws Exception {
        // Each task runs on a new virtual thread
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<String> future = executor.submit(() -> {
                Thread.sleep(10);  // does NOT block an OS thread
                return "Virtual result via executor";
            });
            System.out.println("  " + future.get());
        }
    }

    static void manyVirtualThreads() throws InterruptedException {
        // Create 100k virtual threads to demonstrate lightweight nature
        // (WARNING: creating 100k platform threads would crash or be extremely slow)
        CountDownLatch latch = new CountDownLatch(100_000);

        long start = System.currentTimeMillis();
        for (int i = 0; i < 100_000; i++) {
            Thread.startVirtualThread(() -> {
                latch.countDown();  // just decrement a counter
            });
        }
        latch.await();  // wait for all to complete
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("  100k virtual threads completed in " + elapsed + " ms");
    }

    // ─── EXERCISES ─────────────────────────────────────────
    // EXERCISE 1: Create a program that starts 1,000,000 virtual threads,
    //             each sleeping 10ms and printing "Hello".
    //             (Reduce count if memory is limited.)
    //             Compare with the same number of platform threads.
    // EXERCISE 2: Use Executors.newVirtualThreadPerTaskExecutor() to
    //             submit 10 tasks that call Thread.sleep(1000).
    //             Measure total time — should be ~1s (parallel).
    // EXERCISE 3: When would you NOT use virtual threads?
    //             (Hint: think CPU-bound tasks, native calls, synchronized blocks)
    //             Answer in a comment.
}
