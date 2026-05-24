/*
 * MODULE 06: Concurrency — Threads & Runnables
 * ==============================================
 *
 * THREAD: the smallest unit of execution. Java threads are OS threads
 *         (platform threads) until virtual threads (Java 21).
 *
 * Two ways to create:
 *   1. Extend Thread (override run())
 *   2. Implement Runnable (pass to Thread constructor) — preferred
 *
 * Thread states: NEW → RUNNABLE → BLOCKED/WAITING → TERMINATED
 */

// ─── WAY 1: EXTEND THREAD ─────────────────────────────────
class MyThread extends Thread {
    private final String taskName;

    public MyThread(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(taskName + " - step " + i
                + " (thread: " + Thread.currentThread().getName() + ")");
            try {
                Thread.sleep(100);  // simulate work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

// ─── WAY 2: IMPLEMENT RUNNABLE (preferred) ────────────────
class MyTask implements Runnable {
    private final String name;

    public MyTask(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println(name + " running on "
            + Thread.currentThread().getName());
    }
}

public class ThreadsAndRunnables {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main thread: " + Thread.currentThread().getName());

        // ─── EXTENDING THREAD ──────────────────────────────
        MyThread t1 = new MyThread("Worker-1");
        MyThread t2 = new MyThread("Worker-2");

        t1.start();  // starts a NEW thread (calls run() on that thread)
        t2.start();

        // Wait for threads to finish
        t1.join();   // main waits for t1 to die
        t2.join();
        System.out.println("Both workers finished.\n");

        // ─── RUNNABLE ──────────────────────────────────────
        Thread t3 = new Thread(new MyTask("RunnableTask-1"));
        Thread t4 = new Thread(new MyTask("RunnableTask-2"));

        t3.start();
        t4.start();

        t3.join();
        t4.join();
        System.out.println("Runnable tasks done.\n");

        // ─── LAMBDA RUNNABLE (no separate class) ───────────
        Thread t5 = new Thread(() -> {
            System.out.println("Lambda task on " + Thread.currentThread().getName());
        });
        t5.start();
        t5.join();

        // ─── DAEMON THREAD ─────────────────────────────────
        Thread daemon = new Thread(() -> {
            while (true) {
                // background work
            }
        });
        daemon.setDaemon(true);  // JVM exits when only daemon threads remain
        daemon.start();

        // ─── EXERCISES ─────────────────────────────────────
        // EXERCISE 1: Create 3 threads that each print numbers 1-5.
        //             Start them all and use join().
        //             Observe that output order varies each run.
        // EXERCISE 2: What does Thread.sleep() do?
        //             Why must we handle InterruptedException?
        //             Answer in a comment.
        // EXERCISE 3: What's the difference between t.start() and t.run()?
        //             Try calling t.run() instead of t.start() and observe.
        //             Answer in a comment.
    }
}
