/*
 * MODULE 06: Concurrency — Synchronization
 * ==========================================
 *
 * RACE CONDITION: when multiple threads access shared data concurrently,
 *                  and the result depends on thread scheduling.
 *
 * SOLUTIONS:
 *   - synchronized keyword (intrinsic lock / monitor)
 *   - ReentrantLock (java.util.concurrent.locks)
 *   - volatile (visibility guarantee, no atomicity)
 *   - AtomicInteger / AtomicReference (lock-free, CAS-based)
 */

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// ─── COUNTER WITH RACE CONDITION ──────────────────────────
class UnsafeCounter {
    private int count = 0;

    public void increment() {
        count++;  // NOT atomic: read → increment → write
    }

    public int getCount() {
        return count;
    }
}

// ─── COUNTER WITH synchronized ────────────────────────────
class SafeCounter {
    private int count = 0;

    public synchronized void increment() {
        count++;  // only one thread at a time
    }

    public synchronized int getCount() {
        return count;
    }
}

// ─── COUNTER WITH ReentrantLock ───────────────────────────
class LockedCounter {
    private final Lock lock = new ReentrantLock();
    private int count = 0;

    public void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();  // always unlock
        }
    }

    public int getCount() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }
}

// ─── ATOMIC VARIABLE ──────────────────────────────────────
class AtomicCounter {
    private final AtomicInteger count = new AtomicInteger(0);

    public void increment() {
        count.incrementAndGet();  // atomic, lock-free
    }

    public int getCount() {
        return count.get();
    }
}

public class Synchronization {
    private static final int THREADS = 10;
    private static final int INCREMENTS = 10_000;

    public static void main(String[] args) throws InterruptedException {
        // ─── UNSAFE (wrong result) ─────────────────────────
        UnsafeCounter unsafe = new UnsafeCounter();
        testCounter(unsafe, "UnsafeCounter");
        System.out.println("  Expected: " + (THREADS * INCREMENTS)
            + "  Got: " + unsafe.getCount() + " (WRONG!)\n");

        // ─── SAFE (synchronized) ───────────────────────────
        SafeCounter safe = new SafeCounter();
        testCounter(safe, "SafeCounter (synchronized)");
        System.out.println("  Got: " + safe.getCount() + " (CORRECT)\n");

        // ─── LOCK ──────────────────────────────────────────
        LockedCounter locked = new LockedCounter();
        testCounter(locked, "LockedCounter (ReentrantLock)");
        System.out.println("  Got: " + locked.getCount() + " (CORRECT)\n");

        // ─── ATOMIC ────────────────────────────────────────
        AtomicCounter atomic = new AtomicCounter();
        testCounter(atomic, "AtomicCounter");
        System.out.println("  Got: " + atomic.getCount() + " (CORRECT)\n");

        // ─── VOLATILE ─────────────────────────────────────
        // volatile guarantees visibility but NOT atomicity.
        // For a simple flag, it's perfect:
        //   volatile boolean running = true;
        // But NOT for count++ (need atomic or synchronized).

        System.out.println("All approaches demonstrated.");
    }

    static void testCounter(Object counter, String label)
            throws InterruptedException {
        Thread[] threads = new Thread[THREADS];
        for (int i = 0; i < THREADS; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < INCREMENTS; j++) {
                    if (counter instanceof UnsafeCounter u)  u.increment();
                    else if (counter instanceof SafeCounter s) s.increment();
                    else if (counter instanceof LockedCounter l) l.increment();
                    else if (counter instanceof AtomicCounter a) a.increment();
                }
            });
        }
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();
        System.out.print(label + ": ");
    }

    // ─── EXERCISES ─────────────────────────────────────────
    // EXERCISE 1: Change UnsafeCounter to use volatile on count.
    //             Test it — does it fix the race condition? Why or why not?
    //             Answer in a comment.
    // EXERCISE 2: Create a class `BankAccount` with synchronized withdraw/deposit.
    //             Start 2 threads: one deposits $100 1000 times, the other
    //             withdraws $100 1000 times. Print final balance (should be 0).
    // EXERCISE 3: What's the difference between synchronized and ReentrantLock?
    //             When would you prefer ReentrantLock?
    //             Answer in a comment.
}
