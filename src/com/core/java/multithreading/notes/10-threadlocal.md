# ThreadLocal

## 1. What is ThreadLocal?

`ThreadLocal` is a Java class that allows each thread to maintain its own independent copy of a variable.

In simple words:

**ThreadLocal provides thread-specific data. Each thread can store and access its own value without interfering with other threads' values.**

Normally, when multiple threads access a shared variable, they can see and modify the same data.

With `ThreadLocal`, each thread gets its own separate value.

### Example

```java
private static final ThreadLocal<Integer> threadLocal =
        new ThreadLocal<>();
```

Here, we create one ThreadLocal object that can be accessed by multiple threads.

However, each thread will have its own independent value.

## 2. How does ThreadLocal work internally?

This is the most important concept to understand.

- Each `Thread` internally maintains its own `ThreadLocalMap`.
- `ThreadLocalMap` stores key-value entries.
- The key is the `ThreadLocal` object.
- The value is the data stored by that particular thread.

Suppose we create one ThreadLocal object:

```java
ThreadLocal<Integer> threadLocal = new ThreadLocal<>();
```

Now, three different threads access this same object.

```
// Thread-1
threadLocal.set(100);

// Thread-2
threadLocal.set(200);

// Thread-3
threadLocal.set(300);
```

Conceptually, the internal structure looks like this:

```text
One shared ThreadLocal object
          |
          |
    ThreadLocal<Integer>
          |
    -------------------------
    |           |           |
    v           v           v

 Thread-1    Thread-2    Thread-3
    |           |           |
    v           v           v
ThreadLocal  ThreadLocal  ThreadLocal
   Map          Map         Map
    |           |           |
    v           v           v
  Value       Value       Value
   100          200         300
```

**Important:** The ThreadLocal object itself does not maintain a separate value for every thread. Each thread maintains its own `ThreadLocalMap`.

## 3. How does set() work internally?

When a thread calls:

```
threadLocal.set(100);
```

Java internally performs these operations:

1. Identifies the currently executing thread using `Thread.currentThread()`.
2. Gets that thread's internal `ThreadLocalMap`.
3. Stores the value in that map using the ThreadLocal object as the key.

Conceptually:

```text
Thread-1 executes set(100)
        |
        v
Identify current thread
        |
        v
Get Thread-1's ThreadLocalMap
        |
        v
Store ThreadLocal object as key
and 100 as value
```

Similarly, when Thread-2 calls `set(200)`, the value is stored in Thread-2's own map.

Therefore, both threads can use the same ThreadLocal object but get different values.

## 4. Practical Java Example

Let's understand this with code.

```java
public class ThreadLocalExample {
    // One ThreadLocal object shared by all threads.
    private static final ThreadLocal<Integer> threadLocal = new ThreadLocal<>();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            threadLocal.set(100);
            System.out.println(Thread.currentThread().getName() + " : " + threadLocal.get());
            threadLocal.remove();
        }, "Thread-1");


        Thread t2 = new Thread(() -> {
            threadLocal.set(200);
            System.out.println(Thread.currentThread().getName() + " : " + threadLocal.get());
            threadLocal.remove();
        }, "Thread-2");

        t1.start();
        t2.start();
    }
}
```

Possible output:

```text
Thread-1 : 100
Thread-2 : 200
```

Notice something important:

Both threads are accessing the same ThreadLocal object, but they are getting different values.

Why?

Because each thread has its own `ThreadLocalMap`.

## 5. Important ThreadLocal Methods

| Method           | Description                                           |
|------------------|-------------------------------------------------------|
| `set(value)`     | Stores a value for the current thread.                |
| `get()`          | Retrieves the current thread's value.                 |
| `remove()`       | Removes the current thread's value.                   |
| `initialValue()` | Provides an initial value when first accessed.        |
| `withInitial()`  | Creates a ThreadLocal with an initial-value supplier. |

### A. set()

Stores a value for the currently executing thread.

```
threadLocal.set(100);
```

### B. get()

Retrieves the value associated with the currently executing thread.

```java
Integer value = threadLocal.get();
```

If no value has been set and no initial value is configured, it returns `null`.

### C. remove()

Removes the value associated with the currently executing thread.

```
threadLocal.remove();
```

Important: `remove()` only removes the current thread's value, not the values of other threads.

### D. withInitial()

Instead of manually setting an initial value, we can provide one.

```java
private static final ThreadLocal<Integer> threadLocal = ThreadLocal.withInitial(() -> 0);
```

Now:

```
System.out.println(threadLocal.get());
```

Output:

```text
0
```

If a thread has not stored any value yet, `get()` initializes its value using the supplied function.

## 6. Why is remove() important?

This is particularly important when working with `ExecutorService` and thread pools.

Remember:

**Thread pools reuse worker threads.**

Suppose we have a thread pool with one worker thread.

```java
ExecutorService executor =
        Executors.newFixedThreadPool(1);
```

Now two tasks execute one after another.

### Execution flow

```text
Task-1 executes on Worker-1
          |
          v
Stores user ID = 101 in ThreadLocal
          |
          v
Task-1 completes
          |
          v
Worker-1 is available for reuse
          |
          v
Task-2 executes on Worker-1
          |
          v
Can still access user ID = 101
```

If we don't remove the previous value, Task-2 might access Task-1's data.

This can cause data leakage between tasks.

### A. Incorrect approach – Without remove()

```java
private static final ThreadLocal<Integer> userId = new ThreadLocal<>();
public static void main(String[] args) {
    ExecutorService executor = Executors.newFixedThreadPool(1);
    executor.submit(() -> {
        userId.set(101);
        System.out.println("Task-1: " + userId.get());
        // Missing userId.remove()!
    });

    executor.submit(() -> {
        System.out.println("Task-2: " + userId.get());
    });
    executor.shutdown();
}
```

Possible output:

```text
Task-1: 101
Task-2: 101
```

Task-2 unexpectedly gets Task-1's user ID.

Why?

Because the same worker thread executes both tasks, and its ThreadLocal value was not removed.

### B. Correct approach – Using remove()

```java
private static final ThreadLocal<Integer> userId = new ThreadLocal<>();
public static void main(String[] args) {
    ExecutorService executor = Executors.newFixedThreadPool(1);
    executor.submit(() -> {
        try {
            userId.set(101);
            System.out.println("Task-1: " + userId.get());
        } finally {
            // Clean up the thread-specific value.
            userId.remove();
        }
    });

    executor.submit(() -> {
        System.out.println("Task-2: " + userId.get());
    });

    executor.shutdown();
}
```

Possible output:

```text
Task-1: 101
Task-2: null
```

We use `finally` because cleanup should happen even if an exception occurs.

**Important:**

- If a thread terminates, its ThreadLocalMap becomes eligible for garbage collection along with the thread, assuming nothing else retains it.
- However, thread pool workers usually remain alive and are reused.
- Therefore, explicitly calling `remove()` is important when the task finishes.

## 7. Does ThreadLocal provide thread safety?

ThreadLocal helps avoid sharing the same variable value between threads.

Example:

```java
private static final ThreadLocal<Integer> count = ThreadLocal.withInitial(() -> 0);
```

Each thread gets its own `count`.

```text
Thread-1 → count = 10
Thread-2 → count = 20
Thread-3 → count = 30
```

One thread cannot directly modify another thread's ThreadLocal value through the same ThreadLocal object.

Therefore, there is no race condition between threads over these separate values.

However, remember:

- ThreadLocal does not make a shared object thread-safe.
- If you store a reference to a shared mutable object in ThreadLocal, that object can still be accessed by multiple threads.
- ThreadLocal is not a replacement for synchronization or atomic variables when threads need to coordinate access to shared data.

## 8. Real-world Use Cases

### A. User Context

Store the current user's ID while processing a request.

```java
private static final ThreadLocal<Long> userId = new ThreadLocal<>();
```

For example:

```
try {
    userId.set(101L);
    // Process the user's request.
    // Other methods executing on this thread
    // can access the user ID.

} finally {
    userId.remove();
}
```

### B. Logging / Request Tracking

Store a request ID so that logs generated by the same thread can include the same request identifier.

Example:

```text
Request ID: REQ-101
    |
    v
Controller
    |
    v
Service
    |
    v
Repository
```

All these operations can access the request ID through ThreadLocal, provided they execute on the same thread.

### C. Database Transaction Context

Frameworks such as Spring use thread-bound transaction resources in their imperative transaction management infrastructure.

This helps associate transaction-related resources with the current execution thread.

**Note:** This thread-bound approach does not automatically propagate context across asynchronous thread switches.

## 9. ThreadLocal vs Shared Variable

| Feature           | Shared Variable                      | ThreadLocal                               |
|-------------------|--------------------------------------|-------------------------------------------|
| Data              | Same variable shared between threads | Separate value for each thread            |
| Storage           | Shared object/field                  | Each thread's ThreadLocalMap              |
| Data interference | Possible                             | Separate values do not interfere          |
| Synchronization   | May be required                      | Not needed for separate values themselves |
| Cleanup           | Depends on object lifecycle          | Use remove() when finished                |

## 10. Important Points to Remember

1. `ThreadLocal` provides thread-specific data.
2. Each thread maintains its own `ThreadLocalMap`.
3. The `ThreadLocal` object acts as the key in that map.
4. `set()` stores data for the currently executing thread.
5. `get()` retrieves data for the currently executing thread.
6. `remove()` removes the current thread's value.
7. The same ThreadLocal object can maintain different values for different threads.
8. Thread pools reuse worker threads, so always clean up ThreadLocal values.
9. Use `try-finally` to ensure cleanup.
10. ThreadLocal does not make shared mutable objects thread-safe.

## 11. Final Summary

```text
                 ThreadLocal
                      |
              Same ThreadLocal object
                      |
          +-----------+-----------+
          |           |           |
          v           v           v
       Thread-1    Thread-2    Thread-3
          |           |           |
          v           v           v
     ThreadLocal  ThreadLocal  ThreadLocal
        Map          Map          Map
          |           |           |
          v           v           v
       Value 100   Value 200   Value 300
```

**Remember:**

- Shared variable → Multiple threads access the same value.
- ThreadLocal → Each thread has its own independent value.
- `set()` → Stores the current thread's value.
- `get()` → Retrieves the current thread's value.
- `remove()` → Cleans up the current thread's value.
- Thread pools → Always clean up ThreadLocal values because threads are reused.

## 12. What to Learn Next?

**InheritableThreadLocal**

- Allows a child thread to inherit an initial value from its parent thread.
- Behaves differently from ordinary ThreadLocal.
- Useful to understand how thread-specific context can be inherited when creating child threads.

