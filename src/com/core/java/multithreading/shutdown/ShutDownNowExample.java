package com.core.java.multithreading.shutdown;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ShutDownNowExample {

    public static void main(String[] args) {

        // Create a thread pool with 2 worker threads.
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        // Submit Task-1 to the executor.
        executorService.submit(() -> {

            System.out.println("Submitting task-1");

            try {
                // Simulate a long-running task.
                // The worker thread sleeps for 5 seconds.
                Thread.sleep(5000);

            } catch (InterruptedException e) {

                // shutdownNow() attempts to interrupt running tasks.
                // If this thread is sleeping, it receives InterruptedException.
                // Throwing RuntimeException here terminates this task.
                throw new RuntimeException(e);
            }

            System.out.println("Task-1 completed!");
        });

        // Initiate an immediate shutdown request.
        // 1. ExecutorService stops accepting new tasks.
        // 2. It attempts to interrupt currently running tasks.
        // 3. Tasks waiting in the queue and not yet started are returned
        //    as a List<Runnable>.
        // 4. It does NOT guarantee that running tasks will stop immediately.
        //
        // Note: shutdownNow() does not wait for running tasks to terminate.
        executorService.shutdownNow();

        // Attempt to submit Task-2 after shutdownNow().
        // Since the executor has already been shut down,
        // this task will be rejected with RejectedExecutionException.
        executorService.submit(() -> {
            System.out.println("Submitting task-2");
        });

    }
}