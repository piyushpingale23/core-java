# ForkJoinPool & WorkStealingPool

## 1. Why do we need ForkJoinPool?

Before understanding `ForkJoinPool`, let's understand the problem it solves.

Suppose we have an array containing 1,000 numbers, and we want to calculate their sum.

We can execute this task using a single thread:

```
int sum = 0;
for (int number : numbers) {
    sum += number;
}
```

But the entire task is executed sequentially by one thread.

Instead, we can divide the task into smaller subtasks and execute them using multiple threads.

For example:

```text
              Calculate Sum (1-1000)
                       |
               Divide into two tasks
                  /          \
           Sum (1-500)     Sum (501-1000)
               |                |
         Divide further    Divide further
               |                |
          Smaller tasks    Smaller tasks
               |                |
         Calculate sum     Calculate sum
               \                /
                Combine results
                       |
                  Final Sum
```

This approach is called **Divide and Conquer**.

`ForkJoinPool` is designed to execute these types of tasks efficiently.

## 2. What is ForkJoinPool?

- `ForkJoinPool` is a special type of thread pool introduced in Java 7.
- It is designed to execute tasks that can be divided into smaller independent subtasks.
- It follows the Divide and Conquer approach.
- It uses a technique called Work Stealing to distribute tasks among worker threads.
- It is particularly useful for CPU-intensive and parallelizable tasks.

```java
ForkJoinPool pool = new ForkJoinPool(4);
```

Here, `4` represents the target parallelism level.

It means the pool is configured to support approximately four workers executing tasks in parallel.

**Important:** ForkJoinPool manages its own worker threads. It does not simply divide tasks and leave thread management to us.

Its responsibilities include:

1. Managing worker threads.
2. Scheduling submitted tasks.
3. Executing tasks using worker threads.
4. Distributing work using Work Stealing.
5. Managing idle workers.

## 3. What do Fork and Join mean?

ForkJoinPool works using two important operations:

### Fork

- Divides a bigger task into smaller subtasks.
- Subtasks can be executed independently.
- The subtasks are scheduled for execution by the pool.

### Join

- Waits for a subtask to complete.
- Retrieves its result if the task returns one.

Example:

```text
                Sum(1-8)
               /       \
          Sum(1-4)    Sum(5-8)
           /   \       /   \
         1-2   3-4   5-6   7-8
```

Each smaller task calculates its own sum.

```text
Sum(1-2) = 3
Sum(3-4) = 7
Sum(5-6) = 11
Sum(7-8) = 15

Final Sum = 3 + 7 + 11 + 15 = 36
```

## 4. How does ForkJoinPool work?

`ForkJoinPool` internally uses a technique called **Work Stealing**.

- Each worker thread maintains its own task queue (deque).
- A worker normally executes tasks from its own queue.
- If a worker finishes its tasks and becomes idle, it can steal tasks from another worker's queue.
- This helps distribute work among available threads and reduces idle time.

### Example

Suppose we have three worker threads:

```text
Worker-1 Queue: [Task-1, Task-2, Task-3]
Worker-2 Queue: [Task-4, Task-5]
Worker-3 Queue: []
```

Worker-3 has no tasks, so it can steal a task from Worker-1 or Worker-2.

```text
Before Work Stealing:

Worker-1: [Task-1, Task-2, Task-3]
Worker-2: [Task-4, Task-5]
Worker-3: []

After Work Stealing:

Worker-1: [Task-1, Task-2]
Worker-2: [Task-4, Task-5]
Worker-3: [Task-3]
```

**Main advantage:** Instead of keeping one thread idle while another has pending work, tasks can be redistributed.

## 5. Submission Queue and Work-Stealing Queue

To understand how ForkJoinPool distributes tasks, we need to understand two important internal scheduling structures.

### A. Submission Queue

- Submission queues are used for tasks submitted externally to ForkJoinPool.
- For example, when the main thread calls `pool.submit()` or `pool.execute()`, the task enters the pool through its external submission mechanism.
- These tasks are made available for execution by worker threads.

Example:

```
ForkJoinPool pool = new ForkJoinPool(4);
pool.submit(() -> {
    System.out.println("Task-1");
});
```

Conceptual flow:

```text
       Main Thread
            |
        submit(Task-1)
            |
            v
     Submission Queue
            |
            v
       ForkJoinPool
            |
            v
       Worker Thread
            |
            v
       Execute Task-1
```

### B. Work-Stealing Queue (Worker Queue)

- Each ForkJoinPool worker maintains its own work queue.
- These queues are also called worker queues or work-stealing queues.
- They are used to manage tasks associated with individual workers.
- A worker generally executes its own tasks from its queue.
- Other workers can steal tasks from its queue when they become idle.

Example:

Suppose Worker-1 executes a task that creates two subtasks:

```
leftTask.fork();
rightTask.compute();
```

- `leftTask.fork()` schedules the left subtask.
- The current worker can continue executing the right subtask.
- The forked task is commonly placed in the current worker's queue.

Conceptually:

```text
             Worker-1
                 |
          Divides the task
                 |
          +------+------+
          |             |
       LeftTask      RightTask
          |             |
        fork()        compute()
          |             |
          v             v
     Worker Queue    Execute locally
     of Worker-1
```

## 6. What happens when a worker thread becomes idle?

This is an important part of Work Stealing.

Suppose we have:

```java
ForkJoinPool pool = new ForkJoinPool(3);
```

Conceptually, the pool has:

```text
Submission Queue:
[Task-A, Task-B]

Worker-1 Queue:
[Task-C, Task-D]

Worker-2 Queue:
[Task-E]

Worker-3 Queue:
[]
```

Now Worker-3 has no local tasks.

What happens?

### Step 1: Check its own work queue

Worker-3 checks whether it has local tasks to execute.

If tasks are available, it executes them.

### Step 2: Look for externally submitted tasks

If there are no local tasks, the worker can look for available tasks submitted externally through the submission queues.

### Step 3: Try stealing from another worker

If no suitable submission is available, it can try to steal tasks from another worker's queue.

Example:

```text
Before stealing:

Worker-1: [Task-C, Task-D]
Worker-2: [Task-E]
Worker-3: []

After stealing:

Worker-1: [Task-C]
Worker-2: [Task-E]
Worker-3: [Task-D]
```

Now Worker-3 can execute Task-D.

### Conceptual idle-worker flow

```text
           Worker becomes idle
                    |
                    v
          Check its own queue
                    |
             Task available?
               /       \
             Yes        No
              |          |
              v          v
          Execute    Look for more work
          the task         |
                            v
                 Try external submissions
                            |
                            v
                  Try stealing from
                  another worker queue
                            |
                            v
                    Execute acquired task
```

## 7. How does Work Stealing happen?

There is another interesting detail.

- The owner worker generally processes its own tasks from one end of its deque.
- A stealing worker generally takes tasks from the opposite end.

Example:

```text
Worker-1 Queue:

  [Task-1] [Task-2] [Task-3]
      ^                  ^
      |                  |
  Stealing end       Owner end
```

This helps reduce contention because the owner and stealing workers generally access opposite ends.

## 8. Important classes in ForkJoinPool

There are two important classes used to implement ForkJoin tasks. Means to convert the big task to smaller tasks.

### A. RecursiveTask

- Used when a task needs to return a result.
- Extends `ForkJoinTask`.
- We override the `compute()` method.
- The result is returned from `compute()`.

Example:

```java
import java.util.concurrent.RecursiveTask;

public class SumTask extends RecursiveTask<Integer> {

    private final int[] numbers;
    private final int start;
    private final int end;

    public SumTask(int[] numbers, int start, int end) {
        this.numbers = numbers;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        // Base condition: calculate directly for a small range.
        if (end - start <= 2) {
            int sum = 0;
            for (int i = start; i < end; i++) {
                sum += numbers[i];
            }
            return sum;
        }

        // Divide the task into two smaller tasks.
        int mid = (start + end) / 2;

        SumTask leftTask = new SumTask(numbers, start, mid);
        SumTask rightTask = new SumTask(numbers, mid, end);

        // Fork the left task for execution.
        leftTask.fork();

        // Execute the right task in the current worker.
        int rightResult = rightTask.compute();

        // Wait for the left task and collect its result.
        int leftResult = leftTask.join();

        // Combine both results.
        return leftResult + rightResult;
    }
}
```

**Important methods:**

- `fork()` – Schedules a task for asynchronous execution.
- `compute()` – Performs the actual calculation.
- `join()` – Waits for the task to complete and retrieves its result.

### B. RecursiveAction

- Used when a task does not need to return a result.
- Extends `ForkJoinTask`.
- We override the `compute()` method.
- The `compute()` method returns `void`.

Example:

```java
import java.util.concurrent.RecursiveAction;

public class PrintTask extends RecursiveAction {

    private final int start;
    private final int end;

    public PrintTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    protected void compute() {
        // Base condition.
        if (end - start <= 2) {
            for (int i = start; i < end; i++) {
                System.out.println(Thread.currentThread().getName() + " : " + i);
            }
            return;
        }

        int mid = (start + end) / 2;
        PrintTask leftTask = new PrintTask(start, mid);
        PrintTask rightTask = new PrintTask(mid, end);

        // Execute both subtasks.
        invokeAll(leftTask, rightTask);
    }
}
```

### RecursiveTask vs RecursiveAction

| Feature      | RecursiveTask | RecursiveAction      |
|--------------|---------------|----------------------|
| Return value | Yes           | No                   |
| Parent class | ForkJoinTask  | ForkJoinTask         |
| Method       | compute()     | compute()            |
| Use case     | Calculate sum | Print or update data |


## 9. ForkJoinPool vs ThreadPoolExecutor

Both are thread pools, but they are designed for different types of workloads.

| Feature         | ThreadPoolExecutor                                  | ForkJoinPool                                   |
|-----------------|-----------------------------------------------------|------------------------------------------------|
| Purpose         | General-purpose task execution                      | Divide and conquer                             |
| Task management | Typically uses a shared BlockingQueue               | Uses worker-local deques and submission queues |
| Work stealing   | No built-in work stealing                           | Yes                                            |
| Task types      | Runnable and Callable                               | Runnable, Callable, ForkJoinTask               |
| Best suited for | General background tasks and suitable I/O workloads | CPU-intensive parallelizable tasks             |
| Task splitting  | Usually managed by application code                 | Supports recursive task splitting              |

### ThreadPoolExecutor example

```
ExecutorService executor = Executors.newFixedThreadPool(4);
executor.submit(() -> {
    System.out.println("Executing background task");
});
```

Here, tasks are submitted to a general-purpose thread pool.

### ForkJoinPool example

```java
ForkJoinPool pool = new ForkJoinPool(4);
int result = pool.invoke(
    new SumTask(numbers, 0, numbers.length)
);
```

Here, the task can divide itself into smaller subtasks and execute them in parallel.

## 10. When should we use ForkJoinPool?

Use ForkJoinPool when:

- A task can be divided into smaller independent subtasks.
- The workload is CPU-intensive.
- Subtasks can execute in parallel.
- The overhead of splitting and combining tasks is justified.

Examples:

- Calculating the sum of a large array.
- Parallel sorting.
- Processing large datasets.
- Recursive calculations.
- Image or data processing.

Avoid using it blindly for:

- Long-running blocking I/O operations.
- Tasks that spend most of their time waiting for external services.
- Very small tasks where splitting and scheduling overhead is greater than the actual work.

## 11. Important Points to Remember

1. `ForkJoinPool` is designed for Divide and Conquer tasks.
2. Fork means scheduling smaller subtasks.
3. Join means waiting for a subtask and collecting its result.
4. ForkJoinPool manages its own worker threads.
5. ForkJoinPool uses Work Stealing.
6. Each worker thread maintains its own work queue.
7. Submission queues receive tasks submitted externally to the pool.
8. Worker queues maintain tasks associated with individual workers.
9. Idle workers can look for external submissions or steal tasks from other workers.
10. The owner worker generally processes its tasks from one end, while stealing workers take tasks from the opposite end.
11. `RecursiveTask` is used when a result is required.
12. `RecursiveAction` is used when no result is required.
13. Both classes override the `compute()` method.
14. `Executors.newWorkStealingPool()` creates a ForkJoinPool configured for work stealing.
15. ForkJoinPool can execute normal Runnable and Callable tasks too.
16. CompletableFuture uses the common ForkJoinPool by default for asynchronous operations without a custom executor.
17. ForkJoinPool is especially useful for CPU-intensive parallelizable workloads.

## 12. Final Summary

| Concept            | Meaning                                                      |
|--------------------|--------------------------------------------------------------|
| ForkJoinPool       | Special thread pool for parallelizable tasks                 |
| Divide and Conquer | Dividing a large task into smaller tasks                     |
| Fork               | Schedule a subtask for execution                             |
| Join               | Wait for a subtask and collect its result                    |
| Submission Queue   | Receives externally submitted tasks                          |
| Worker Queue       | Holds tasks associated with a worker                         |
| Work Stealing      | Idle workers steal tasks from busy workers                   |
| RecursiveTask      | ForkJoin task that returns a result                          |
| RecursiveAction    | ForkJoin task that does not return a result                  |
| WorkStealingPool   | Factory method that creates a work-stealing ForkJoinPool     |
| commonPool()       | Shared ForkJoinPool used by default by many async operations |

**Remember:**

- `ThreadPoolExecutor` → General-purpose task execution.
- `ForkJoinPool` → Manages worker threads and supports Divide and Conquer task execution.
- `Submission Queue` → Where external tasks enter the pool.
- `Worker Queue` → Where individual workers manage their tasks.
- `Work Stealing` → Helps balance tasks between worker threads.
- `RecursiveTask` / `RecursiveAction` → Define how a task is divided and executed.

