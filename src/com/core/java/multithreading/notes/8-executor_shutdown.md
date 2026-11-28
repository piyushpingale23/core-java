# ExecutorService Shutdown

## 1. Why do we need to shut down an ExecutorService?

When we create an `ExecutorService`, it manages worker threads to execute submitted tasks.

After completing our work, we should shut down the executor to release its resources.

Important:
- ExecutorService manages its worker threads.
- Worker threads can remain alive even after all submitted tasks are completed.
- Therefore, we should shut down the executor when it is no longer required.

## 2. shutdown()

`shutdown()` initiates an orderly (graceful) shutdown of the executor.

### How does it work?

1. Stops accepting new tasks.
2. Previously accepted tasks (running or waiting in the queue) are allowed to complete.
3. Currently running tasks are not interrupted.
4. `shutdown()` returns immediately without waiting for submitted tasks to finish.
5. Worker threads continue executing accepted tasks in the background.
6. Once all accepted tasks are completed, the executor terminates.

**Remember:** `shutdown()` stops accepting new tasks, but allows previously accepted tasks to complete in the background.

### Example

```java
package com.core.java.multithreading.shutdown;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ShutDownExample {

    public static void main(String[] args) {
        // Create a thread pool with 2 worker threads.
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        // Submit Task-1.
        executorService.submit(() -> {
            System.out.println("Submitting task-1");
        });

        // Initiate orderly shutdown.
        // Previously submitted tasks are allowed to complete.
        // No new tasks will be accepted.
        executorService.shutdown();

        // This task will be rejected because shutdown() was called.
        executorService.submit(() -> {
            System.out.println("Submitting task-2");
        });

    }
}
```

### Execution flow

```text
Create ExecutorService
        |
        v
Submit Task-1
        |
        v
Task-1 accepted
        |
        v
Call shutdown()
        |
        v
Stop accepting new tasks
        |
        v
Previously accepted tasks complete
        |
        v
Worker threads terminate
```

**Important:** Submitting a new task after `shutdown()` results in `RejectedExecutionException`.

## 3. shutdownNow()

`shutdownNow()` initiates an attempt to stop the executor immediately.

### How does it work?

1. Stops accepting new tasks.
2. Attempts to interrupt currently running tasks.
3. Tasks that have not started are removed from the queue and returned as a `List<Runnable>`.
4. It does not guarantee that running tasks will stop immediately.
5. It does not wait for running tasks to terminate.

### Example

```java
package com.core.java.multithreading.shutdown;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ShutDownNowExample {

    public static void main(String[] args) {

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        executorService.submit(() -> {
            System.out.println("Submitting task-1");
            try {
                // Simulate a long-running task.
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                // shutdownNow() attempts to interrupt this task.
                // Sleeping thread receives InterruptedException.
                System.out.println("Task-1 interrupted!");
                // Restore the interrupted status if needed.
                Thread.currentThread().interrupt();
            }
            System.out.println("Task-1 completed!");
        });

        // Attempts to interrupt running tasks.
        // Also removes tasks that have not started.
        executorService.shutdownNow();
        
        // This task will be rejected.
        executorService.submit(() -> {
            System.out.println("Submitting task-2");
        });

    }
}
```

### Execution flow

```text
Create ExecutorService
        |
        v
Submit Task-1
        |
        v
Task-1 accepted
        |
        v
Call shutdownNow()
        |
        |----------------------------|
        v                            v
Stop accepting new tasks       Interrupt running tasks
        |                            |
        v                            v
Reject new submissions       Task receives interruption
        |                            |
        |                            v
        |                    Task may terminate
        |
        v
Return tasks not yet started
```

## 4. awaitTermination()

`awaitTermination()` is used to wait for the executor to terminate.

### Why do we need it?

Remember:

`shutdown()` does not wait for submitted tasks to complete.

Suppose we want to shut down the executor and wait until all accepted tasks finish.

We can use `awaitTermination()`.

### Syntax

```
executorService.awaitTermination(10, TimeUnit.SECONDS);
```

Here:
- `10` = Maximum waiting time.
- `TimeUnit.SECONDS` = Time unit.

### How does it work?

1. First, call `shutdown()` or `shutdownNow()`.
2. Call `awaitTermination()`.
3. The calling thread waits until either:
    - All tasks complete and the executor terminates, or
    - The specified timeout expires.
4. It returns `true` if the executor terminated within the timeout.
5. It returns `false` if the timeout expires before termination.

### Example

```java
package com.core.java.multithreading.shutdown;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class AwaitTerminationExample {

    public static void main(String[] args) {

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        executorService.submit(() -> {
            try {
                System.out.println("Task-1 started");
                Thread.sleep(3000);
                System.out.println("Task-1 completed");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Stop accepting new tasks.
        executorService.shutdown();

        try {
            // Main thread waits for at most 5 seconds.
            boolean terminated = executorService.awaitTermination(5, TimeUnit.SECONDS);
            if (terminated) {
                System.out.println("Executor terminated successfully");
            } else {
                System.out.println("Timeout occurred!");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}
```

### Execution flow

```text
Main Thread
    |
    v
Submit Task-1
    |
    v
Call shutdown()
    |
    v
Call awaitTermination()
    |
    v
Main Thread waits
    |
    v
Task-1 completes
    |
    v
Executor terminates
    |
    v
awaitTermination() returns true
    |
    v
Main Thread continues
```

**Important:** `awaitTermination()` does not initiate shutdown. It only waits for termination.

## 5. shutdown() vs shutdownNow() vs awaitTermination()

| Feature                           | shutdown() | shutdownNow()                  | awaitTermination()     |
|-----------------------------------|------------|--------------------------------|------------------------|
| Stops accepting new tasks         | Yes        | Yes                            | No                     |
| Allows accepted tasks to complete | Yes        | Attempts to stop running tasks | Does not control tasks |
| Interrupts running tasks          | No         | Attempts                       | No                     |
| Returns tasks not yet started     | No         | Yes                            | No                     |
| Waits for termination             | No         | No                             | Yes                    |
| Has timeout parameter             | No         | No                             | Yes                    |

## 6. Important points to remember

1. `shutdown()` = Stop accepting new tasks, but allow accepted tasks to complete in background.
2. `shutdownNow()` = Attempt to interrupt running tasks and return tasks that have not started.
3. `awaitTermination()` = Wait for executor termination for a specified time.
4. `isShutdown()` = Check whether shutdown has been initiated.
5. `isTerminated()` = Check whether the executor has completely terminated.
6. Calling `shutdown()` does not mean all tasks have immediately completed.
7. Calling `shutdownNow()` does not guarantee that all running tasks will stop.

## 7. Final summary

| Method               | Simple meaning                        |
|----------------------|---------------------------------------|
| `shutdown()`         | Gracefully stop the executor          |
| `shutdownNow()`      | Request immediate stopping            |
| `awaitTermination()` | Wait for the executor to terminate    |
| `isShutdown()`       | Check whether shutdown started        |
| `isTerminated()`     | Check whether termination is complete |
