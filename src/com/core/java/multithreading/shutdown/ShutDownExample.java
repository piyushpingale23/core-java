package com.core.java.multithreading.shutdown;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ShutDownExample {

    public static void main(String[] args) {

        // Create a thread pool with 2 worker threads.
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        // Submit Task-1 to the executor.
        // The executor accepts the task and executes it using a worker thread.
        executorService.submit(() -> {
            System.out.println("Submitting task-1");
        });

        // Initiate an orderly shutdown of the executor.
        // 1. ExecutorService stops accepting new tasks.
        // 2. Tasks submitted before shutdown() are allowed to complete.
        // 3. It does NOT immediately stop currently running tasks.
        // 4. It does NOT wait for all tasks to finish.
        executorService.shutdown();

        // Attempt to submit Task-2 after shutdown().
        // Since shutdown() has already been called, the executor
        // will reject this new task and throw RejectedExecutionException.
        executorService.submit(() -> {
            System.out.println("Submitting task-2");
        });

    }
}