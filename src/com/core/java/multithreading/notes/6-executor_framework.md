# Executor Framework & CompletableFuture

# Part 1: Executor Framework

## 1. What is the Executor Framework?

The Executor Framework is a Java concurrency framework used to manage and execute multiple tasks using threads.

It was introduced in Java 5 under the `java.util.concurrent` package.

### Why do we need it?

Suppose we have an e-commerce application where multiple customers place orders simultaneously.

We can create a new thread for every order:

```java
public void processOrder(int orderId) {
    Thread thread = new Thread(() -> {
        System.out.println("Processing order: " + orderId);
    });
    thread.start();
}
```

This approach works, but creating a new thread for every task has some problems:

1. Thread creation has a cost.
2. Threads consume memory because each thread has its own stack.
3. Managing thousands of threads becomes difficult.
4. We cannot properly control the number of concurrent threads.
5. We need to manage thread lifecycle ourselves.

### Solution: Thread Pool

Instead of creating a new thread for every task, we create a pool of reusable worker threads.

When a task arrives:

- If a worker thread is available, it executes the task.
- If all core workers are busy, the task is placed in a queue.
- If the queue is full, additional workers can be created up to the maximum pool size.
- If the maximum pool size is reached and the queue is full, the task is rejected.

**Advantages:**

- Reuses existing threads.
- Reduces thread creation overhead.
- Controls concurrent task execution.
- Provides better resource management.
- Provides lifecycle management.

---

## 2. Executor Framework Hierarchy

The important interfaces and classes are:

```text
Executor (Interface)
       |
       v
ExecutorService (Interface)
       |
       v
AbstractExecutorService (Abstract Class)
       |
       v
ThreadPoolExecutor (Concrete Class)
```

### 2.1 Executor Interface

`Executor` is the simplest interface in the Executor Framework.

Its responsibility is to execute a submitted task.

It provides one method:

```java
public interface Executor {
    void execute(Runnable command);
}
```

Example:

```
Executor executor = new ThreadPoolExecutor(
        2,
        4,
        60,
        TimeUnit.SECONDS,
        new LinkedBlockingQueue<>()
);
executor.execute(() -> {
    System.out.println("Task executed by: " +Thread.currentThread().getName());
});
```

**Important points:**

- Executor accepts Runnable tasks.
- It provides the `execute()` method.
- It does not itself manage a thread pool.
- Actual execution behavior depends on its implementation.

For example, an Executor can execute tasks directly on the calling thread:

```
Executor executor = Runnable::run;
executor.execute(() ->
    System.out.println(Thread.currentThread().getName())
);
```

### 2.2 ExecutorService Interface

`ExecutorService` extends the Executor interface.

It provides additional methods to manage task execution and the executor lifecycle.

Why do we need ExecutorService?

In real applications, we also need to:

- Submit tasks and get their results.
- Cancel tasks.
- Check task completion.
- Stop accepting new tasks.
- Wait for submitted tasks to finish.

### Important methods

| Method               | Responsibility                                         |
|----------------------|--------------------------------------------------------|
| `execute()`          | Execute a Runnable task                                |
| `submit()`           | Submit a task and return Future                        |
| `shutdown()`         | Stop accepting new tasks                               |
| `shutdownNow()`      | Attempt to stop running tasks and return queued tasks  |
| `isShutdown()`       | Check whether shutdown was initiated                   |
| `isTerminated()`     | Check whether all tasks have completed after shutdown  |
| `awaitTermination()` | Wait for executor termination                          |
| `invokeAll()`        | Submit multiple tasks and wait for all to finish       |
| `invokeAny()`        | Submit multiple tasks and return one successful result |

### 2.3 execute() vs submit()

**execute():**

- Accepts Runnable.
- Does not return a result.
- Does not return Future.
- Uncaught task exceptions can be handled by the worker thread's uncaught exception mechanism.

```
ExecutorService executor = Executors.newFixedThreadPool(2);
executor.execute(() -> {
    System.out.println("Processing order");
});
executor.shutdown();
```

**submit():**

- Accepts Runnable or Callable.
- Returns a Future.
- Allows us to retrieve the result when using Callable.
- Allows task cancellation.
- Exceptions from submitted tasks can be retrieved through Future.get().

```
ExecutorService executor = Executors.newFixedThreadPool(2);
Future<Integer> future = executor.submit(() -> {
    System.out.println("Calculating order amount");
    return 5000;
});
try {
    Integer result = future.get();
    System.out.println("Order amount: " + result);
} catch (Exception e) {
    e.printStackTrace();
}
executor.shutdown();
```

**Important:** `future.get()` is a blocking operation. If the result is not ready, the calling thread waits until it becomes available.

---

## 3. What is Future?

Future represents the result of an asynchronous computation.

Think of it as a reference or receipt that we receive after submitting a task.

The task may still be running, but we already have a Future representing its result.

### Important Future methods

| Method               | Purpose                                          |
|----------------------|--------------------------------------------------|
| `get()`              | Get result; blocks if not ready                  |
| `get(timeout, unit)` | Wait for result up to a specified time           |
| `cancel(true)`       | Attempt cancellation and interruption if running |
| `isDone()`           | Check whether task completed                     |
| `isCancelled()`      | Check whether task was cancelled                 |

Example:

```
ExecutorService executor = Executors.newFixedThreadPool(2);
Future<String> future = executor.submit(() -> {
    Thread.sleep(2000);
    return "Order processed successfully";
});
System.out.println("Task submitted");
System.out.println("Is completed? " + future.isDone());
String result = future.get();
System.out.println(result);
executor.shutdown();
```

### Execution flow

```text
Main Thread
    |
    |---- Submit task
    |
    |---- Receive Future
    |
    |---- Check isDone()
    |         |
    |         |---- false
    |
    |---- future.get()
              |
              |---- Main thread waits
              |
              |---- Worker completes task
              |
              |---- Result becomes available
              |
              |---- Main thread resumes
```

**Remember:**

- Executor executes the task.
- Future represents the task's result and completion.
- Future does not execute the task itself.

---

## 4. Runnable vs Callable

Callable is another important interface in Java concurrency.

| Runnable                          | Callable                     |
|-----------------------------------|------------------------------|
| Provides `run()`                  | Provides `call()`            |
| Does not return a result          | Can return a result          |
| Cannot declare checked exceptions | Can throw checked exceptions |
| Used with execute() and submit()  | Used with submit()           |

Example:

```java
Callable<Integer> task = () -> {
    int price = 1000;
    int tax = 200;
    return price + tax;
};
```

Submitting Callable:

```
ExecutorService executor = Executors.newFixedThreadPool(2);
Future<Integer> future = executor.submit(task);
System.out.println(future.get());
executor.shutdown();
```

Output:

```text
1200
```

---

## 5. What is ThreadPoolExecutor?

`ThreadPoolExecutor` is the actual implementation that manages the thread pool.

It is a concrete class that extends `AbstractExecutorService`.

Its responsibilities include:

1. Managing worker threads.
2. Managing the task queue.
3. Creating new worker threads.
4. Reusing existing threads.
5. Terminating idle threads.
6. Handling rejected tasks.

**Important:**

- ExecutorService provides the API.
- ThreadPoolExecutor provides the actual thread pool implementation.

### 5.1 ThreadPoolExecutor Constructor

```java
ThreadPoolExecutor executor =
        new ThreadPoolExecutor(
                2,
                4,
                60,
                TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(3)
        );
```

Constructor:

```java
ThreadPoolExecutor(
    int corePoolSize,
    int maximumPoolSize,
    long keepAliveTime,
    TimeUnit unit,
    BlockingQueue<Runnable> workQueue
);
```

### 1. corePoolSize

Represents the core number of worker threads that the pool maintains.

Example:

```
corePoolSize = 2;
```

It means the executor can create and maintain 2 core worker threads as tasks arrive.

Core threads generally remain alive even when there are no tasks.

### 2. maximumPoolSize

Represents the maximum number of worker threads the pool can create.

Example:

```
maximumPoolSize = 4;
```

It means the executor can create up to 4 worker threads.

When core threads are busy and the task queue is full, additional threads can be created up to this limit.

### 3. keepAliveTime

Specifies how long an additional idle worker thread should wait for new tasks before terminating.

Example:

```
keepAliveTime = 60;
unit = TimeUnit.SECONDS;
```

Suppose:

- Core pool size = 2.
- Maximum pool size = 4.
- All 4 threads were created.
- Workload decreases.

The additional 2 threads can terminate after remaining idle for 60 seconds.

By default, core threads do not terminate simply because they are idle.

We can enable core thread timeout using:

```
executor.allowCoreThreadTimeOut(true);
```

### 4. workQueue

Stores submitted tasks that are waiting for execution.

Example:

```
new LinkedBlockingQueue<>(3)
```

It means the queue can hold a maximum of 3 waiting tasks.

---

## 6. How ThreadPoolExecutor Works Internally

Let's consider this configuration:

```
corePoolSize = 2;
maximumPoolSize = 4;
queueSize = 3;
```

### Scenario 1: First task arrives

T1 arrives.

- No worker threads exist.
- Executor creates the first core worker.
- Thread 1 executes T1.

```text
Thread 1 ---> T1 (Running)

Queue: Empty
```

### Scenario 2: Second task arrives

T2 arrives.

- Thread 1 is busy.
- Executor creates another core worker.
- Thread 2 executes T2.

```text
Thread 1 ---> T1 (Running)
Thread 2 ---> T2 (Running)

Queue: Empty
```

### Scenario 3: Third task arrives

T3 arrives.

Both core threads are busy.

Therefore, T3 is placed in the queue.

```text
Thread 1 ---> T1 (Running)
Thread 2 ---> T2 (Running)

Queue:
[T3]
```

### Scenario 4: Fourth and fifth tasks arrive

T4 and T5 arrive.

Both are placed in the queue.

```text
Thread 1 ---> T1 (Running)
Thread 2 ---> T2 (Running)

Queue:
[T3] [T4] [T5]
```

Now the queue is full.

### Scenario 5: Sixth task arrives

T6 arrives.

- Both core threads are busy.
- Queue is full.
- Executor creates an additional worker thread.

```text
Thread 1 ---> T1 (Running)
Thread 2 ---> T2 (Running)
Thread 3 ---> T6 (Running)

Queue:
[T3] [T4] [T5]
```

### Scenario 6: Seventh task arrives

T7 arrives.

The executor creates another worker thread.

```text
Thread 1 ---> T1 (Running)
Thread 2 ---> T2 (Running)
Thread 3 ---> T6 (Running)
Thread 4 ---> T7 (Running)

Queue:
[T3] [T4] [T5]
```

Now the maximum pool size is reached.

### Scenario 7: Eighth task arrives

T8 arrives.

- All 4 worker threads are busy.
- Queue is full.
- Maximum pool size is reached.

Therefore, T8 is rejected according to the configured rejection policy.

### Complete execution rule

```text
New task arrives
       |
       v
Are core workers available to be created?
       |
       |---- YES ---> Create core worker and execute task
       |
       |---- NO
              |
              v
         Try adding task to queue
              |
              v
          Is queue full?
              |
              |---- NO ---> Task waits in queue
              |
              |---- YES
                     |
                     v
              Is maximum pool size reached?
                     |
                     |---- NO ---> Create additional worker
                     |
                     |---- YES ---> Reject task
```

**Most important point:**

ThreadPoolExecutor does not immediately create additional threads when core threads are busy.

It first tries to put the task into the queue.

Only when the queue is full does it create additional threads beyond the core size.

---

## 7. Thread Reuse

What happens when a worker thread completes its task?

Suppose Thread 1 finishes T1.

1. Thread 1 does not get destroyed.
2. It checks the task queue.
3. It picks up the next waiting task.
4. It executes that task.

Before completion:

```text
Thread 1 ---> T1 (Running)
Thread 2 ---> T2 (Running)
Thread 3 ---> T6 (Running)
Thread 4 ---> T7 (Running)

Queue: [T3] [T4] [T5]
```

After T1 completes:

```text
Thread 1 ---> T3 (Running)
Thread 2 ---> T2 (Running)
Thread 3 ---> T6 (Running)
Thread 4 ---> T7 (Running)

Queue: [T4] [T5]
```

This is called **Thread Reuse**.

The same worker thread executes multiple tasks instead of creating a new thread for every task.

---

## 8. RejectedExecutionHandler

When all worker threads are busy and the queue is full, the executor cannot accept another task through normal execution.

This is where `RejectedExecutionHandler` comes into the picture.

Java provides four built-in rejection policies.

| Policy              | Behaviour                                             |
|---------------------|-------------------------------------------------------|
| AbortPolicy         | Throws RejectedExecutionException                     |
| CallerRunsPolicy    | Executes task in the calling thread                   |
| DiscardPolicy       | Silently discards the new task                        |
| DiscardOldestPolicy | Removes the oldest queued task and retries submission |

Example:

```java
ThreadPoolExecutor executor =
        new ThreadPoolExecutor(
                2,
                4,
                60,
                TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(3),
                new ThreadPoolExecutor.AbortPolicy()
        );
```

If the pool and queue are full, the executor throws:

```
RejectedExecutionException
```

### When should we use these policies?

**AbortPolicy**

Use when losing a task is unacceptable and the application should handle rejection explicitly.

**CallerRunsPolicy**

Use when slowing down the submitting thread is an acceptable form of backpressure.

**DiscardPolicy**

Use only when silently losing a task is acceptable.

**DiscardOldestPolicy**

Use when older queued tasks are less important than newer tasks.

Be careful with DiscardPolicy and DiscardOldestPolicy in business applications because they can silently lose important work.

---

## 9. Types of BlockingQueue

ThreadPoolExecutor uses BlockingQueue to store pending tasks.

Some common implementations:

| Queue                 | Behaviour                                                        |
|-----------------------|------------------------------------------------------------------|
| LinkedBlockingQueue   | Linked-node-based queue; can be bounded or effectively unbounded |
| ArrayBlockingQueue    | Fixed-capacity array-based queue                                 |
| SynchronousQueue      | Does not store tasks; directly hands tasks to workers            |
| PriorityBlockingQueue | Processes tasks according to priority ordering                   |

### Why does queue selection matter?

Consider:

```
corePoolSize = 2;
maximumPoolSize = 10;
new LinkedBlockingQueue<>();
```

This creates an effectively unbounded queue.

You might expect the executor to create 10 threads when there are many tasks.

But it generally won't!

Why?

Because the queue can keep accepting tasks.

The executor creates additional threads beyond the core size only when the queue is full.

Therefore:

- It normally creates only 2 worker threads.
- Additional tasks keep waiting in the queue.
- maximumPoolSize effectively has no practical role in increasing the pool size.
- If tasks arrive faster than they complete, the queue can grow significantly and consume memory.

**Important:** Always consider queue capacity when configuring a production thread pool.

---

## 10. Practical ThreadPoolExecutor Example

Let's implement everything using an e-commerce order-processing system.

Configuration:

- Core threads = 2.
- Maximum threads = 4.
- Queue capacity = 3.
- Keep alive time = 60 seconds.
- Rejection policy = AbortPolicy.

```java
import java.util.concurrent.*;

public class OrderProcessing {
    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(2, 4, 60, TimeUnit.SECONDS, new LinkedBlockingQueue<>(3), new ThreadPoolExecutor.AbortPolicy());
        for (int i = 1; i <= 10; i++) {
            int orderId = i;
            try {
                executor.execute(() -> {
                    System.out.println("Processing Order: " + orderId + " | Thread: " + Thread.currentThread().getName());
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    System.out.println("Completed Order: " + orderId);
                });
            } catch (RejectedExecutionException e) {
                System.out.println("Order rejected: " + orderId);
            }
        }
        executor.shutdown();
    }
}
```

### Expected task allocation

| Tasks    | Behaviour                      |
|----------|--------------------------------|
| 1, 2     | Executed by core threads       |
| 3, 4, 5  | Added to queue                 |
| 6, 7     | Executed by additional threads |
| 8, 9, 10 | Rejected                       |

The exact execution and completion order can vary because multiple threads execute concurrently.

---

## 11. Shutdown vs shutdownNow

### shutdown()

```
executor.shutdown();
```

Behaviour:

1. Stops accepting new tasks.
2. Previously submitted tasks are allowed to execute.
3. Once all tasks complete, worker threads terminate.

### shutdownNow()

```
executor.shutdownNow();
```

Behaviour:

1. Attempts to interrupt currently executing tasks.
2. Removes waiting tasks from the queue and returns them.
3. Does not guarantee that running tasks will stop.

**Important:** Java interruption is cooperative. A task must respond to interruption for it to stop promptly.

### Graceful shutdown example

```
executor.shutdown();
try {
    if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
        executor.shutdownNow();
    }
} catch (InterruptedException e) {
    executor.shutdownNow();
    Thread.currentThread().interrupt();
}
```

This is a common graceful shutdown pattern.

---

## 12. Executors Utility Class

Java provides a utility class called `Executors`.

It provides factory methods to create commonly used executors without manually constructing ThreadPoolExecutor.

### Important methods

| Method                      | Purpose                                              |
|-----------------------------|------------------------------------------------------|
| `newFixedThreadPool(n)`     | Creates a pool with a fixed number of worker threads |
| `newSingleThreadExecutor()` | Creates an executor with one worker thread           |
| `newCachedThreadPool()`     | Creates threads dynamically and reuses idle threads  |
| `newScheduledThreadPool(n)` | Executes tasks after a delay or periodically         |

Example:

```java
ExecutorService executor = Executors.newFixedThreadPool(3);
```

Its general configuration is:

```text
corePoolSize    = 3
maximumPoolSize = 3
keepAliveTime   = 0
workQueue       = unbounded LinkedBlockingQueue
```

**Production consideration:**

These factory methods are convenient, but some use unbounded queues or potentially unbounded thread creation.

For applications requiring strict resource control, explicitly configuring ThreadPoolExecutor with a bounded queue and a suitable rejection policy is often preferable.

---

# Part 2: CompletableFuture

## 13. What is CompletableFuture?

`CompletableFuture` is a Java class used to perform asynchronous and non-blocking programming.

It was introduced in Java 8.

It implements two interfaces:

```
public class CompletableFuture<T>
        implements Future<T>, CompletionStage<T>
```

### Why do we need CompletableFuture?

We have already learned Future.

Future allows us to submit an asynchronous task and retrieve its result.

But Future has some limitations.

For example:

```java
Future<Integer> future1 = executor.submit(() -> 100);

Future<Integer> future2 = executor.submit(() -> 200);

Integer result1 = future1.get();

Integer result2 = future2.get();

Integer total = result1 + result2;
```

Problems:

1. `get()` is blocking.
2. We have to manually retrieve results.
3. Chaining multiple asynchronous operations is difficult.
4. Combining multiple asynchronous results is difficult.
5. We cannot easily define what should happen after a task completes.

### Solution: CompletableFuture

CompletableFuture allows us to chain multiple operations without manually blocking after every operation.

For example:

```text
Fetch Order
     |
     v
Calculate Price
     |
     v
Apply Discount
     |
     v
Generate Invoice
     |
     v
Return Result
```

Each operation can execute asynchronously, and its result can be passed to the next operation.

This is called **Asynchronous Task Chaining**.

### Important capabilities

- Execute tasks asynchronously.
- Return results.
- Chain multiple operations.
- Combine results from multiple tasks.
- Handle exceptions.
- Execute callbacks when tasks complete.
- Use custom thread pools.

---

## 14. Understanding CompletableFuture with an Example

Consider an e-commerce application.

When a customer places an order, we need to:

1. Fetch order details.
2. Calculate the total amount.
3. Apply a discount.
4. Generate the final invoice.

Instead of manually managing each thread, we can chain these operations using CompletableFuture.

```
CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching order details");
            return 1000;
        }).thenApply(amount -> {
            System.out.println("Applying discount");
            return amount - 100;
        }).thenApply(amount -> {
            System.out.println("Generating invoice");
            return amount;
        });

Integer result = future.get();
System.out.println("Final Amount: " + result);
```

Output:

```text
Fetching order details
Applying discount
Generating invoice
Final Amount: 900
```

### Visual execution flow

```text
supplyAsync()
     |
     | Fetch order details
     | Returns 1000
     |
     v
thenApply()
     |
     | Apply discount
     | 1000 - 100 = 900
     |
     v
thenApply()
     |
     | Generate invoice
     | Returns 900
     |
     v
future.get()
     |
     v
Final Amount = 900
```

**Important:**

- `supplyAsync()` starts an asynchronous computation.
- `thenApply()` processes the result of the previous operation.
- The result of one operation becomes the input of the next operation.
- `get()` waits for the final result.

---

## 15. runAsync() vs supplyAsync()

These are two methods used to start asynchronous tasks.

### 15.1 runAsync()

`runAsync()` is used when we want to execute a task asynchronously but do not need a return value.

It accepts a Runnable.

```java
CompletableFuture<Void> future =
        CompletableFuture.runAsync(() -> {
            System.out.println("Sending email using: " + Thread.currentThread().getName());
        });
```

Important points:

- Executes Runnable asynchronously.
- Does not return a result.
- Returns `CompletableFuture<Void>`.

Example use cases:

- Sending notifications.
- Sending emails.
- Logging events.
- Performing background operations.

### 15.2 supplyAsync()

`supplyAsync()` is used when we want to execute a task asynchronously and get a result.

It accepts a Supplier.

```
CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> {
            System.out.println("Calculating amount using: " + Thread.currentThread().getName());
            return 1000;
        });

Integer result = future.get();
System.out.println(result);
```

Important points:

- Executes Supplier asynchronously.
- Returns a result.
- Returns `CompletableFuture<T>`.

Example use cases:

- Fetching customer details.
- Calculating order amount.
- Fetching product information.
- Calling an external service.

### Difference

| runAsync()                      | supplyAsync()                        |
|---------------------------------|--------------------------------------|
| Accepts Runnable                | Accepts Supplier                     |
| Does not return a result        | Returns a result                     |
| Returns CompletableFuture<Void> | Returns CompletableFuture<T>         |
| Used for tasks without a result | Used for tasks that produce a result |

---

## 16. thenApply() vs thenApplyAsync()

These methods are used to process the result of the previous CompletableFuture operation.

### 16.1 thenApply()

`thenApply()` takes the result of the previous operation, processes it and returns a new result.

Example:

```
CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching price");
            return 1000;
        }).thenApply(price -> {
            System.out.println("Applying discount");
            return price - 100;
        });
System.out.println(future.get());
```

Output:

```text
Fetching price
Applying discount
900
```

Here:

1. `supplyAsync()` returns 1000.
2. `thenApply()` receives 1000.
3. It subtracts 100.
4. It returns 900.

### 16.2 thenApplyAsync()

`thenApplyAsync()` also processes the previous result, but schedules the operation for asynchronous execution.

```
CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetch Thread: " + Thread.currentThread().getName());
            return 1000;
        }).thenApplyAsync(price -> {
            System.out.println("Discount Thread: " + Thread.currentThread().getName());
            return price - 100;
        });
System.out.println(future.get());
```

The dependent operation is scheduled asynchronously.

It normally runs on a different worker thread, but Java does not guarantee that it will always be a different physical thread.

### thenApply() vs thenApplyAsync()

| thenApply()                                                                               | thenApplyAsync()                                            |
|-------------------------------------------------------------------------------------------|-------------------------------------------------------------|
| Non-async dependent operation                                                             | Async dependent operation                                   |
| May run on the thread completing the previous stage                                       | Schedules execution through an executor                     |
| May run on the thread registering the callback if the previous stage is already completed | Uses the default asynchronous executor or supplied executor |
| No executor parameter required                                                            | Can accept a custom Executor                                |

**Important:** `thenApply()` does not always execute on the same thread as `supplyAsync()`. It depends on which thread completes the previous stage and when the callback is registered.

---

## 17. thenCompose() vs thenComposeAsync()

These methods are used when one asynchronous operation depends on the result of another asynchronous operation.

They are especially useful when one operation itself returns a CompletableFuture.

### Understanding the problem

Suppose:

1. We fetch customer details.
2. Using the customer ID, we fetch their orders.

The second operation depends on the first operation's result.

Example:

```java
CompletableFuture<CompletableFuture<String>> future =
        CompletableFuture.supplyAsync(() -> {
            return 101;
        }).thenApply(customerId -> {
            return CompletableFuture.supplyAsync(() -> {
                return "Orders for customer: " + customerId;
            });
        });
```

Here, we get:

```
CompletableFuture<CompletableFuture<String>>
```

Why?

Because:

- `supplyAsync()` returns a CompletableFuture.
- `thenApply()` returns another CompletableFuture.
- But the operation inside thenApply() also returns a CompletableFuture.

Therefore, we end up with nested CompletableFuture objects.

### Solution: thenCompose()

`thenCompose()` flattens the nested CompletableFuture into a single CompletableFuture.

```
CompletableFuture<String> future =
        CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching customer ID");
            return 101;
        }).thenCompose(customerId -> {
            System.out.println("Fetching customer orders");
            return CompletableFuture.supplyAsync(() -> {
                return "Orders for customer: " + customerId;
            });
        });
System.out.println(future.get());
```

Output:

```text
Fetching customer ID
Fetching customer orders
Orders for customer: 101
```

### Visual understanding

Using thenApply():

```text
CompletableFuture<Integer>
          |
          v
       thenApply()
          |
          v
CompletableFuture<CompletableFuture<String>>
          |
          v
       Nested Future
```

Using thenCompose():

```text
CompletableFuture<Integer>
          |
          v
      thenCompose()
          |
          v
CompletableFuture<String>
```

**Remember:**

- `thenApply()` transforms a result.
- `thenCompose()` chains another asynchronous operation and flattens the nested Future.

### thenComposeAsync()

`thenComposeAsync()` performs the same composition but schedules the dependent operation asynchronously.

```
CompletableFuture<String> future =
        CompletableFuture.supplyAsync(() -> 101)
        .thenComposeAsync(customerId ->
                CompletableFuture.supplyAsync(() -> {
                    return "Orders for customer: " + customerId;
                })
        );
System.out.println(future.get());
```

### Difference

| thenCompose()                                 | thenComposeAsync()                         |
|-----------------------------------------------|--------------------------------------------|
| Composes dependent stages                     | Composes dependent stages asynchronously   |
| May execute on the previous completion thread | Schedules the function through an executor |
| Flattens nested CompletableFuture             | Also flattens nested CompletableFuture     |

---

## 18. thenAccept()

`thenAccept()` is used when we want to consume the result of the previous operation but do not need to return another result.

It accepts a Consumer.

Example:

```java
CompletableFuture<Void> future =
        CompletableFuture.supplyAsync(() -> {
            return 1000;
        }).thenAccept(amount -> {
            System.out.println("Final amount: " + amount);
        });
```

Output:

```text
Final amount: 1000
```

Important points:

- Receives the previous operation's result.
- Performs an action using that result.
- Does not return a result.
- Returns `CompletableFuture<Void>`.

Example use cases:

- Printing a result.
- Sending a notification.
- Saving a result to a log.
- Updating an external system.

### thenAcceptAsync()

There is also an asynchronous version:

```java
CompletableFuture<Void> future =
        CompletableFuture.supplyAsync(() -> 1000)
        .thenAcceptAsync(amount -> {
            System.out.println("Amount: " + amount + " | Thread: " + Thread.currentThread().getName());
        });
```

The action is scheduled for asynchronous execution.

---

## 19. thenCombine()

`thenCombine()` is used when we want to combine the results of two independent CompletableFuture operations.

Suppose we have an e-commerce application.

We need to:

1. Fetch product price.
2. Fetch delivery charges.
3. Calculate the final amount.

Both operations are independent, so they can execute concurrently.

### Example

```
CompletableFuture<Integer> priceFuture =
        CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching product price");
            return 1000;
        });

CompletableFuture<Integer> deliveryFuture =
        CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching delivery charges");
            return 100;
        });

CompletableFuture<Integer> finalAmountFuture =
        priceFuture.thenCombine(
                deliveryFuture,
                (price, delivery) -> {
                    System.out.println("Combining results");
                    return price + delivery;
                }
        );
System.out.println(finalAmountFuture.get());
```

Output:

```text
Fetching product price
Fetching delivery charges
Combining results
1100
```

### Visual execution flow

```text
             Start
               |
       -------------------
       |                 |
       v                 v
 Fetch Product       Fetch Delivery
    Price               Charges
       |                 |
       v                 v
    1000                100
       |                 |
       -------+-----------
              |
              v
         thenCombine()
              |
              v
       1000 + 100
              |
              v
           1100
```

Important points:

- Both CompletableFuture operations can execute independently.
- `thenCombine()` waits for both results.
- It combines both results.
- It returns a new CompletableFuture containing the combined result.

### thenCombineAsync()

It is also available:

```java
CompletableFuture<Integer> result =
        priceFuture.thenCombineAsync(
                deliveryFuture,
                (price, delivery) -> price + delivery
        );
```

The combining function is scheduled asynchronously.

---

## 20. CompletableFuture Methods – Quick Comparison

| Method               | Purpose                                           | Returns                   |
|----------------------|---------------------------------------------------|---------------------------|
| `runAsync()`         | Execute asynchronous task without result          | `CompletableFuture<Void>` |
| `supplyAsync()`      | Execute asynchronous task with result             | `CompletableFuture<T>`    |
| `thenApply()`        | Transform previous result                         | `CompletableFuture<U>`    |
| `thenApplyAsync()`   | Transform result asynchronously                   | `CompletableFuture<U>`    |
| `thenCompose()`      | Chain another Future and flatten it               | `CompletableFuture<U>`    |
| `thenComposeAsync()` | Asynchronously compose another Future             | `CompletableFuture<U>`    |
| `thenAccept()`       | Consume previous result without returning a value | `CompletableFuture<Void>` |
| `thenAcceptAsync()`  | Consume result asynchronously                     | `CompletableFuture<Void>` |
| `thenCombine()`      | Combine results of two Futures                    | `CompletableFuture<V>`    |
| `thenCombineAsync()` | Combine results asynchronously                    | `CompletableFuture<V>`    |

---

## 21. Which Thread Executes CompletableFuture Operations?

This is one of the most important concepts to understand.

Do all CompletableFuture operations execute on the same thread?

**No. It depends on whether we use a non-async or async method.**

There are two important categories.

### 21.1 Non-Async Methods

Examples:

```
thenApply()
thenCompose()
thenAccept()
thenCombine()
```

These methods do not explicitly schedule the dependent operation on another executor.

The dependent operation may execute:

1. On the thread that completes the previous CompletableFuture.
2. On the thread that registers the dependent operation, if the previous CompletableFuture has already completed.

Therefore, we cannot guarantee that it always executes on the same thread.

Example:

```java
CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> {
            System.out.println("Task 1: " + Thread.currentThread().getName());
            return 100;
        }).thenApply(result -> {
            System.out.println("Task 2: " + Thread.currentThread().getName());
            return result + 100;
        });
```

The dependent operation may execute on the thread that completed the first operation.

### 21.2 Async Methods

Examples:

```
thenApplyAsync()
thenComposeAsync()
thenAcceptAsync()
thenCombineAsync()
```

These methods schedule the dependent operation for asynchronous execution.

By default, they use `ForkJoinPool.commonPool()`.

We can also provide our own Executor.

Example:

```java
CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> {
            System.out.println("Task 1: " + Thread.currentThread().getName());
            return 100;
        }).thenApplyAsync(result -> {
            System.out.println("Task 2: " + Thread.currentThread().getName());
            return result + 100;
        });
```

The second operation is scheduled through the default asynchronous executor.

It may use a different worker thread, but a different thread is not guaranteed.

### 21.3 Using a Custom Thread Pool

We can provide our own Executor instead of using the default common pool.

```
ExecutorService executor = Executors.newFixedThreadPool(2);
CompletableFuture<Integer> future =
        CompletableFuture.supplyAsync(() -> {
            System.out.println("Task 1: " + Thread.currentThread().getName());
            return 100;
        }, executor).thenApplyAsync(result -> {
            System.out.println("Task 2: " + Thread.currentThread().getName());
            return result + 100;
        }, executor);
System.out.println(future.get());
executor.shutdown();
```

Now both asynchronous stages use the provided executor.

The executor manages the worker threads and can reuse them.

### Thread execution summary

| Method               | Execution behaviour                                                         |
|----------------------|-----------------------------------------------------------------------------|
| `runAsync()`         | Default asynchronous executor unless custom Executor is supplied            |
| `supplyAsync()`      | Default asynchronous executor unless custom Executor is supplied            |
| `thenApply()`        | May execute on previous completion thread or registering thread             |
| `thenApplyAsync()`   | Schedules through an executor                                               |
| `thenCompose()`      | May execute on previous completion thread or registering thread             |
| `thenComposeAsync()` | Schedules through an executor                                               |
| `thenAccept()`       | May execute on previous completion thread or registering thread             |
| `thenAcceptAsync()`  | Schedules through an executor                                               |
| `thenCombine()`      | Combining function may execute on a completion thread or registering thread |
| `thenCombineAsync()` | Schedules combining function through an executor                            |

**Important rules:**

1. Async methods do not guarantee a different physical thread.
2. Async methods use the default asynchronous executor unless a custom executor is provided.
3. Non-async methods do not guarantee execution on the same thread as the previous operation.
4. A thread pool may reuse the same worker thread for multiple asynchronous tasks.
5. `get()` blocks the calling thread, not the worker thread executing the computation.

---

## 22. CompletableFuture vs Future

| Future                                         | CompletableFuture                                               |
|------------------------------------------------|-----------------------------------------------------------------|
| Introduced in Java 5                           | Introduced in Java 8                                            |
| Represents asynchronous computation            | Represents and supports composition of asynchronous computation |
| `get()` is commonly used to retrieve results   | Supports chaining without manually calling get() between stages |
| Limited chaining support                       | Supports extensive chaining                                     |
| Limited result combination                     | Supports combining multiple tasks                               |
| Does not provide built-in completion callbacks | Provides completion callbacks and dependent stages              |
| Cancellation supported                         | Cancellation supported                                          |

**Important:** CompletableFuture implements Future, so it also supports `get()` and `cancel()`.

However, CompletableFuture provides additional capabilities such as task chaining, result transformation and composition.

---

# Part 3: Final Revision

## 23. Complete Architecture

```text
                    Application
                         |
                         v
                  ExecutorService
                         |
                         v
                 ThreadPoolExecutor
                         |
              -----------------------
              |                     |
              v                     v
        Worker Threads         BlockingQueue
              |
              v
         Execute Tasks
              |
              v
            Future
              |
              v
      CompletableFuture
              |
       -------------------
       |        |        |
       v        v        v
    thenApply thenCompose thenCombine
       |        |        |
       v        v        v
   Transform  Chain    Combine
    Result    Future   Results
```

## Important Points to Remember

1. Executor Framework helps manage multiple tasks without manually creating threads for every task.
2. ExecutorService provides the API to submit and manage tasks.
3. ThreadPoolExecutor manages actual worker threads and task queues.
4. Core threads are created before tasks are queued.
5. Additional threads are created only when the queue is full and the maximum pool size has not been reached.
6. Worker threads are reused to execute multiple tasks.
7. Future represents the result of an asynchronous computation.
8. Callable can return a result, whereas Runnable does not.
9. `future.get()` blocks the calling thread until the result is available.
10. `shutdown()` allows submitted tasks to finish, whereas `shutdownNow()` attempts to interrupt running tasks.
11. CompletableFuture supports asynchronous programming and task chaining.
12. `runAsync()` executes a task without returning a result.
13. `supplyAsync()` executes a task and returns a result.
14. `thenApply()` transforms the result of a previous operation.
15. `thenCompose()` chains another asynchronous operation and flattens nested CompletableFuture objects.
16. `thenAccept()` consumes a result without returning another result.
17. `thenCombine()` combines results from two independent CompletableFuture operations.
18. Async methods schedule dependent operations through an executor.
19. Non-async methods may execute on the previous completion thread or the thread registering the callback.
20. Async methods do not guarantee that a new physical thread will be created.
21. CompletableFuture does not automatically make shared mutable data thread-safe.

---

**Final takeaway:**

ExecutorService provides the API to submit and manage tasks, while ThreadPoolExecutor manages the actual worker threads, task queue, thread reuse, and task rejection.

CompletableFuture builds on asynchronous computation by allowing us to transform, chain, combine and consume results without manually blocking between every operation.

Remember: ThreadPoolExecutor manages how tasks are assigned to threads. CompletableFuture manages the flow of asynchronous operations. Neither automatically makes shared application data thread-safe.