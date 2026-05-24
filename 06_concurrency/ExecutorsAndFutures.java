/*
 * MODULE 06: Concurrency — Executors & Futures
 * ==============================================
 *
 * ExecutorService: high-level thread pool management.
 *   - submit(Callable) → Future<T>
 *   - submit(Runnable) → Future<?>
 *   - invokeAll(collection) → List<Future<T>>
 *   - shutdown() / awaitTermination()
 *
 * CompletableFuture (Java 8+): composable asynchronous programming.
 *   - thenApply, thenAccept, thenCompose, allOf, anyOf
 *   - exceptionally, handle (error handling)
 */

import java.util.concurrent.*;
import java.util.List;

public class ExecutorsAndFutures {

    public static void main(String[] args) throws Exception {
        // ─── THREAD POOL ──────────────────────────────────
        ExecutorService executor = Executors.newFixedThreadPool(4);

        // Submit Callable (returns a value)
        Callable<String> task = () -> {
            String name = Thread.currentThread().getName();
            return "Hello from " + name;
        };

        Future<String> future = executor.submit(task);
        System.out.println("Future result: " + future.get());  // blocks until done

        // ─── MULTIPLE TASKS ───────────────────────────────
        List<Callable<Integer>> tasks = List.of(
            () -> { Thread.sleep(100); return 1; },
            () -> { Thread.sleep(50);  return 2; },
            () -> { Thread.sleep(200); return 3; }
        );

        List<Future<Integer>> results = executor.invokeAll(tasks);
        for (Future<Integer> f : results) {
            System.out.println("  invokeAll result: " + f.get());
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        // ─── COMPLETABLEFUTURE (composable async) ─────────
        System.out.println("\n--- CompletableFuture ---");

        CompletableFuture.supplyAsync(() -> {
            System.out.println("  Supply on: " + Thread.currentThread().getName());
            return 10;
        }).thenApplyAsync(x -> {
            System.out.println("  ThenApply on: " + Thread.currentThread().getName());
            return x * 2;
        }).thenAccept(result -> {
            System.out.println("  Final result: " + result);
        }).join();  // wait for completion

        // ─── COMBINING ────────────────────────────────────
        CompletableFuture<String> hello = CompletableFuture.supplyAsync(() -> "Hello");
        CompletableFuture<String> world = CompletableFuture.supplyAsync(() -> "World");

        String combined = hello.thenCombine(world, (a, b) -> a + " " + b).join();
        System.out.println("  Combined: " + combined);

        // ─── ERROR HANDLING ────────────────────────────────
        CompletableFuture<Object> errorFuture = CompletableFuture
            .supplyAsync(() -> { throw new RuntimeException("Boom!"); })
            .exceptionally(ex -> "Recovered from: " + ex.getMessage());

        System.out.println("  " + errorFuture.join());

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Create a thread pool with 2 threads.
        //             Submit 5 tasks that each sleep(200) and print their name.
        //             Notice only 2 run at a time.
        // EXERCISE 2: Use CompletableFuture.allOf() to run 3 async tasks
        //             and wait for all to complete. Print "All done" afterward.
        // EXERCISE 3: What is the difference between thenApply and thenApplyAsync?
        //             Answer in a comment.
    }
}
