# Thread Life Cycle

## 1. Introduction

A Java thread goes through different states during its lifetime.

The Java Thread Life Cycle defines the different states a thread can enter, from creation until execution finishes.

Java officially provides six thread states:

1. NEW
2. RUNNABLE
3. BLOCKED
4. WAITING
5. TIMED_WAITING
6. TERMINATED

These states are defined in the `Thread.State` enum.

---

## 2. Java Thread Life Cycle Diagram

```text
                 start()
    NEW ------------------------> RUNNABLE
                                      |
                                      | Scheduler gives CPU
                                      v
                               Running (conceptual)
                                      |
              +---------------------+----------------------+
              |                     |                      |
              | Lock unavailable    | wait()               | sleep()
              v                     v                      v
           BLOCKED              WAITING              TIMED_WAITING
              |                     |                      |
              | Lock acquired       | notify()/interrupt   | Timeout expires
              |                     |                      |
              +---------------------+----------------------+
                                    |
                                    v
                                RUNNABLE
                                    |
                                    | run() completes
                                    v
                               TERMINATED
```

Note: RUNNING is a conceptual execution condition within Java's RUNNABLE state. It is not a separate official Java thread state.

---

## 3. Explanation of Each State

### 3.1 NEW

When we create a thread using the `new` keyword, it enters the NEW state.

Example:

```java
Thread t1 = new Thread(() -> System.out.println("Thread running"));
```

Characteristics:

- Thread object is created.
- Thread execution has not started.
- `start()` has not been called.

Transition:

```text
NEW -- start()--> RUNNABLE
```

### 3.2 RUNNABLE

When we call `start()`, the thread enters RUNNABLE.

Example:

```
t1.start();
```

Characteristics:

- Thread is eligible for execution.
- It may be waiting for CPU time.
- It may currently be executing on the CPU.
- OS scheduler decides when it gets CPU time.

**Important:**

Java's RUNNABLE state includes both:

1. Ready to run (waiting for CPU).
2. Running (currently executing on CPU).

Java does not define a separate RUNNING state.

### 3.3 BLOCKED

A thread enters BLOCKED when it is waiting to acquire a monitor lock.

Example:

```java
public class Main {

    synchronized void print() {
        System.out.println("Inside synchronized method");
    }

    public static void main(String[] args) {

        Main obj = new Main();

        Thread t1 = new Thread(obj::print);
        Thread t2 = new Thread(() -> {
            obj.print();
        });

        t1.start();
        t2.start();
    }
}
```

Suppose T1 acquires the monitor lock.

T2 tries to execute the same synchronized method but cannot acquire the lock.

Therefore:

```text
T1 = RUNNABLE / executing
T2 = BLOCKED
```

When T1 releases the lock, T2 can acquire it and become RUNNABLE.

**Important:**

BLOCKED specifically means waiting to acquire a Java monitor lock.

### 3.4 WAITING

A thread enters WAITING when it waits indefinitely for another thread to perform a particular action.

Common methods:

- `wait()`
- `join()`
- `LockSupport.park()`

Example:

```
synchronized (obj) {
    obj.wait();
}
```

Characteristics:

- Thread waits indefinitely.
- It does not consume CPU while waiting.
- It waits until notified, interrupted, or otherwise released from waiting.

Another thread can notify it:

```
synchronized (obj) {
    obj.notify();
}
```

**Important:**

- `wait()` releases the monitor lock.
- `notify()` does not immediately release the lock.
- The notifying thread must release the monitor before the waiting thread can reacquire it.
- After reacquiring the lock, the waiting thread continues in RUNNABLE state.

### 3.5 TIMED_WAITING

A thread enters TIMED_WAITING when it waits for a specified period.

Common methods:

| Method                    | Purpose                                 |
|---------------------------|-----------------------------------------|
| `Thread.sleep(2000)`      | Waits approximately 2 seconds           |
| `obj.wait(2000)`          | Waits for notification or timeout       |
| `t1.join(2000)`           | Waits for another thread with a timeout |
| `LockSupport.parkNanos()` | Parks for a specified duration          |

Example:

```
Thread.sleep(2000);
```

Characteristics:

- Thread waits for a specified period.
- It does not execute during that waiting period.
- When timeout expires, it becomes RUNNABLE.

**Important:**

`sleep()` does not release any monitor locks held by the thread.

### 3.6 TERMINATED

A thread enters TERMINATED when its execution finishes.

Example:

```
Thread t1 = new Thread(() -> {
    System.out.println("Task completed");
});
t1.start();
```

When the `run()` method finishes, the thread enters TERMINATED.

Characteristics:

- Thread execution is completed.
- Thread cannot be restarted.
- Calling `start()` again throws `IllegalThreadStateException`.

---

## 4. Important Thread Methods and State Transitions

### 4.1 start()

```
t1.start();
```

- Starts a new thread of execution.
- Thread moves from NEW to RUNNABLE.
- JVM and OS arrange for its execution.

### 4.2 yield()

```
Thread.yield();
```

- Gives other runnable threads an opportunity to execute.
- Current thread remains RUNNABLE.
- Does not guarantee context switching.

### 4.3 wait()

```
synchronized (obj) {
    obj.wait();
}
```

- Moves thread to WAITING.
- Releases the monitor lock of the object.
- Waits until notification, interruption, or another permitted wake-up condition.

### 4.4 sleep()

```
Thread.sleep(2000);
```

- Moves thread to TIMED_WAITING.
- Waits approximately 2 seconds.
- Does not release monitor locks.
- After timeout, thread becomes RUNNABLE.

### 4.5 join()

```
t1.join();
```

Suppose Thread 2 calls `t1.join()`.

Thread 2 waits until Thread 1 completes.

```text
Thread 1 = Running
Thread 2 = WAITING

Thread 1 completes
        |
        v
Thread 2 = RUNNABLE
```

### 4.6 interrupt()

```
t1.interrupt();
```

- Requests interruption of a thread.
- It does not forcibly terminate the thread.
- A thread in `sleep()`, `wait()`, or `join()` generally wakes with `InterruptedException`.
- The thread should handle the interruption and exit gracefully when appropriate.

### 4.7 stop() — Deprecated

`Thread.stop()` is deprecated and should not be used.

It can terminate a thread unexpectedly and leave shared data inconsistent.

Use cooperative cancellation with `interrupt()` instead.

---

## 5. Difference Between BLOCKED, WAITING and TIMED_WAITING

| BLOCKED                               | WAITING                                                | TIMED_WAITING                                     |
|---------------------------------------|--------------------------------------------------------|---------------------------------------------------|
| Waiting for monitor lock              | Waiting indefinitely                                   | Waiting for specified time                        |
| Monitor lock acquisition              | `wait()`                                               | `sleep()`                                         |
|                                       | `join()`                                               | `wait(timeout)`                                   |
|                                       | `park()`                                               | `join(timeout)`                                   |
| Becomes RUNNABLE after acquiring lock | Becomes eligible after notification or another wake-up | Becomes eligible after timeout or another wake-up |

---

## 6. Important Points to Remember

1. Creating a thread object does not start its execution.
2. Calling `start()` moves the thread from NEW to RUNNABLE.
3. Calling `run()` directly is just a normal method call; it does not start a new thread.
4. RUNNABLE includes both ready-to-run and currently-running threads.
5. BLOCKED means waiting to acquire a monitor lock.
6. WAITING means waiting indefinitely for another thread's action.
7. TIMED_WAITING means waiting for a specified duration.
8. `wait()` releases the monitor lock.
9. `sleep()` does not release monitor locks.
10. `notify()` does not immediately release the monitor lock.
11. A thread cannot be restarted after TERMINATED.
12. `Thread.stop()` is deprecated and should not be used.

---

## 7. Final Summary

| State         | Meaning                                          |
|---------------|--------------------------------------------------|
| NEW           | Thread object created, execution not started     |
| RUNNABLE      | Ready to execute or currently executing          |
| BLOCKED       | Waiting to acquire a monitor lock                |
| WAITING       | Waiting indefinitely for another thread's action |
| TIMED_WAITING | Waiting for a specified duration                 |
| TERMINATED    | Thread execution completed                       |

**Remember:**

A Java thread starts in NEW, becomes RUNNABLE after `start()`, may enter BLOCKED, WAITING or TIMED_WAITING depending on what it is doing, and finally reaches TERMINATED when its execution completes.