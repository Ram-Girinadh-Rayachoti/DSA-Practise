package JavaPrograms;


import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class CounterExercise {

    private static final int THREADS = 8;
    private static final int INCREMENTS_PER_TASK = 100_000;
    private static final int EXPECTED =
            THREADS * INCREMENTS_PER_TASK;

    // 1. synchronized: visibility + mutual exclusion
    static class SynchronizedCounter {
        private int count = 0;

        public synchronized void increment() {
            count++;
        }

        public synchronized int getCount() {
            return count;
        }
    }

    // 2. volatile: visibility, but NOT atomic increment
    static class VolatileCounter {
        private volatile int count = 0;

        public void increment() {
            count++; // Intentionally unsafe
        }

        public int getCount() {
            return count;
        }
    }

    // 3. AtomicInteger: atomic increment
    static class AtomicCounter {
        private final AtomicInteger count =
                new AtomicInteger(0);

        public void increment() {
            count.incrementAndGet();
        }

        public int getCount() {
            return count.get();
        }
    }

    // Shared helper: run tasks concurrently in a pool
    static void runTasks(
            ExecutorService pool,
            Runnable incrementTask
    ) throws InterruptedException, ExecutionException {

        Future<?>[] futures = new Future<?>[THREADS];

        for (int i = 0; i < THREADS; i++) {
            futures[i] = pool.submit(() -> {
                for (int j = 0; j < INCREMENTS_PER_TASK; j++) {
                    incrementTask.run();
                }
            });
        }

        // Wait for every task to finish and surface failures.
        for (Future<?> future : futures) {
            future.get();
        }
    }

    public static void main(String[] args) throws Exception {
        ExecutorService pool =
                Executors.newFixedThreadPool(THREADS);

        try {
            SynchronizedCounter sync = new SynchronizedCounter();
            runTasks(pool, sync::increment);
            System.out.println(
                    "synchronized: " + sync.getCount()
                            + " / " + EXPECTED);

            VolatileCounter vol = new VolatileCounter();
            runTasks(pool, vol::increment);
            System.out.println(
                    "volatile:     " + vol.getCount()
                            + " / " + EXPECTED);

            AtomicCounter atomic = new AtomicCounter();
            runTasks(pool, atomic::increment);
            System.out.println(
                    "AtomicInteger: " + atomic.getCount()
                            + " / " + EXPECTED);
        } finally {
            pool.shutdown();
            if (!pool.awaitTermination(10, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
        }
    }
}
