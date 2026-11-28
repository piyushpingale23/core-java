# ScheduledThreadPoolExecutor

## 1. What is ScheduledThreadPoolExecutor?

`ScheduledThreadPoolExecutor` is a thread pool that allows us to execute tasks:

1. After a specific delay.
2. Repeatedly at fixed time intervals.
3. Repeatedly with a fixed delay after the previous execution completes.

It is part of the Java Executor Framework and implements the `ScheduledExecutorService` interface.

**In simple words:**

- `ThreadPoolExecutor` → Executes submitted tasks using worker threads.
- `ScheduledThreadPoolExecutor` → Executes tasks using worker threads, with scheduling support.

## 2. Why do we need ScheduledThreadPoolExecutor?

Suppose we have the following requirements:

1. Execute a task after 5 seconds.
2. Execute a task every 10 seconds.
3. Execute a task 5 seconds after the previous execution completes.

A normal `ExecutorService` does not provide these scheduling methods.

We use `ScheduledThreadPoolExecutor` for these requirements.

## 3. How does it work?

1. We submit a task with a delay or repetition configuration.
2. The executor maintains the task in its scheduling queue.
3. When the task becomes eligible for execution, a worker thread executes it.
4. For periodic tasks, the executor schedules the next execution according to the scheduling policy.

**Important:** A scheduled time indicates when a task becomes eligible to execute. It does not guarantee execution at the exact specified time.

## 4. Creating ScheduledThreadPoolExecutor

We can create it directly:

```java
ScheduledThreadPoolExecutor executor = new ScheduledThreadPoolExecutor(2);
```

Here:

- `2` means the core pool size is 2.
- It creates and manages worker threads as required.
- It supports delayed and periodic task execution.

We can also create it using the Executors factory:

```java
ScheduledExecutorService executor = Executors.newScheduledThreadPool(2);
```

Both approaches provide scheduled execution.

## 5. Important scheduling methods

There are three important scheduling methods.

### A. schedule()

Used when we want to execute a task only once after a specified delay.

**Example:**

```
executor.schedule(
    () -> System.out.println("Task executed!"),
    5,
    TimeUnit.SECONDS
);
```

Here:
- Initial delay = 5 seconds.
- 5 seconds means the task will not execute before 5 seconds, but it may execute later depending on worker availability and CPU scheduling.
- Task executes only once.

**Execution flow:**

```text
Task submitted
      |
      v
Wait for 5 seconds
      |
      v
Execute task once
      |
      v
Task completed
```

### B. scheduleAtFixedRate()

Used when we want to execute a task repeatedly based on fixed scheduled start times.

**Example:**

```
executor.scheduleAtFixedRate(
    () -> System.out.println("Task executed!"),
    2,
    5,
    TimeUnit.SECONDS
);
```

Here:
- Initial delay = 2 seconds.
- Period = 5 seconds.

**Execution flow (assuming each execution takes 1 second):**

```text
2 sec       7 sec       12 sec      17 sec
  |           |            |           |
  v           v            v           v
 Task-1      Task-2       Task-3      Task-4
```

The next execution is scheduled based on the previous execution's scheduled start time, not its completion time.

**Important points:**

- The same periodic task does not execute concurrently with itself.
- If an execution takes longer than the period, the next execution starts after the previous execution completes.
- It does not run multiple overlapping executions of the same periodic task.

### C. scheduleWithFixedDelay()

Used when we want a fixed delay between the completion of one execution and the start of the next.

**Example:**

```
executor.scheduleWithFixedDelay(
    () -> System.out.println("Task executed!"),
    2,
    5,
    TimeUnit.SECONDS
);
```

Here:
- Initial delay = 2 seconds.
- Delay after completion = 5 seconds.

**Execution flow (assuming each execution takes 3 seconds):**

```text
2 sec             10 sec             18 sec
  |                  |                  |
  v                  v                  v
 Task-1             Task-2             Task-3
  |                  |                  |
  |-- 3 sec --|      |-- 3 sec --|
              |                  |
              |-- 5 sec wait --  |
```

**Understanding:**

- Task-1 starts at approximately 2 seconds.
- Task-1 completes at approximately 5 seconds.
- Executor waits another 5 seconds.
- Task-2 starts at approximately 10 seconds.

Therefore:

**Next execution start = Previous execution completion + Fixed delay**

## 6. Difference between scheduleAtFixedRate() and scheduleWithFixedDelay()

Suppose:
- Initial delay = 2 seconds.
- Period/delay = 5 seconds.
- Task execution time = 3 seconds.

| Feature                            | scheduleAtFixedRate()                           | scheduleWithFixedDelay()                                   |
|------------------------------------|-------------------------------------------------|------------------------------------------------------------|
| Scheduling based on                | Previous scheduled start time                   | Previous completion time                                   |
| Waiting period                     | Fixed rate                                      | Fixed delay after completion                               |
| Same task overlaps itself?         | No                                              | No                                                         |
| If task takes longer than interval | Next execution starts after previous completion | Next execution waits the configured delay after completion |

**Remember:**

- Fixed Rate → Based on scheduled start times.
- Fixed Delay → Based on completion time.

## 7. Complete example

```java
package com.core.java.multithreading.scheduled;

import java.util.concurrent.*;

public class ScheduledExecutorExample {

    public static void main(String[] args) {

        // Create a scheduled thread pool with 2 worker threads.
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(2);

        // Execute only once after 3 seconds.
        executor.schedule(() -> {
            System.out.println("One-time task: " + Thread.currentThread().getName());
        }, 3, TimeUnit.SECONDS);

        // Execute repeatedly at a fixed rate.
        // Initial delay = 2 seconds.
        // Period = 5 seconds.
        executor.scheduleAtFixedRate(() -> {
            System.out.println("Fixed-rate task: " + Thread.currentThread().getName());
        }, 2, 5, TimeUnit.SECONDS);

        // Execute repeatedly with a fixed delay.
        // Initial delay = 2 seconds.
        // Delay after completion = 5 seconds.
        executor.scheduleWithFixedDelay(() -> {
            System.out.println("Fixed-delay task: " + Thread.currentThread().getName());
        }, 2, 5, TimeUnit.SECONDS);

    }
}
```

**Note:** Periodic tasks continue running until cancelled or the executor is shut down. This example intentionally does not shut down the executor.

## 8. What is ScheduledFuture?

Scheduling methods return a `ScheduledFuture` object.

It represents the scheduled task.

Using `ScheduledFuture`, we can:

1. Cancel the scheduled task.
2. Check whether the task is completed.
3. Retrieve the result of a one-time task if it returns a value.

**Example:**

```
ScheduledFuture<?> future = executor.scheduleAtFixedRate(
    () -> System.out.println("Running task"),
    2,
    5,
    TimeUnit.SECONDS
);

// Cancel future executions.
future.cancel(false);
```

### What does cancel(false) mean?

- Cancels future executions.
- Does not interrupt an execution that is already running.

## 9. ThreadPoolExecutor vs ScheduledThreadPoolExecutor

| Feature             | ThreadPoolExecutor      | ScheduledThreadPoolExecutor |
|---------------------|-------------------------|-----------------------------|
| Immediate execution | Yes                     | Yes                         |
| Delayed execution   | No built-in scheduling  | Yes                         |
| Periodic execution  | No built-in scheduling  | Yes                         |
| Worker threads      | Yes                     | Yes                         |
| Task queue          | Usually a BlockingQueue | DelayedWorkQueue            |
| Main purpose        | General task execution  | Scheduled task execution    |

## 10. When should we use ScheduledThreadPoolExecutor?

Use it for:

1. Running background jobs after a specific delay.
2. Periodic database cleanup.
3. Refreshing cached data periodically.
4. Sending scheduled notifications.
5. Monitoring application health at regular intervals.
6. Running periodic status checks.

## 11. Important points to remember

1. `schedule()` → Execute once after a delay.
2. `scheduleAtFixedRate()` → Execute repeatedly based on scheduled start times.
3. `scheduleWithFixedDelay()` → Execute repeatedly with a delay after completion.
4. `ScheduledFuture` → Represents a scheduled task and supports cancellation.
5. `cancel(false)` → Cancel without interrupting a running execution.
6. `cancel(true)` → Attempt to interrupt a running execution.

## 12. Final summary

| Requirement                                        | Method                     |
|----------------------------------------------------|----------------------------|
| Run after 5 seconds                                | `schedule()`               |
| Run every 5 seconds based on scheduled start times | `scheduleAtFixedRate()`    |
| Wait 5 seconds after each execution completes      | `scheduleWithFixedDelay()` |
| Cancel a scheduled task                            | `future.cancel()`          |
| Check whether a task is cancelled                  | `future.isCancelled()`     |
| Shut down the executor                             | `shutdown()`               |

**Easy way to remember:**

- `schedule()` = One-time execution.
- `scheduleAtFixedRate()` = Fixed rate.
- `scheduleWithFixedDelay()` = Fixed delay after completion.
