# Monitor Lock

## 1. What is a Monitor Lock?

A Monitor Lock (also called an Intrinsic Lock) is a mechanism provided by Java to control access to shared resources.

Every Java object can be associated with a monitor lock.

When a thread enters a synchronized method or block, it must acquire the monitor lock associated with that object.

If another thread already owns that lock, the new thread must wait.

### Example

```java
public class Main {

    synchronized void print() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {
        Main obj = new Main();
        Thread t1 = new Thread(obj::print);
        Thread t2 = new Thread(obj::print);
        t1.start();
        t2.start();
    }
}
```

Both threads are trying to execute the same synchronized method on the same object.

Suppose T1 acquires the lock first.

```text
T1 = RUNNABLE (owns monitor lock)
T2 = BLOCKED  (waiting for monitor lock)
```

When T1 exits the synchronized method, it releases the lock.

T2 can then acquire the lock and execute the method.

**Important:** Only one thread can own a particular object's monitor lock at a time.

---

## 2. How to Acquire and Release a Monitor Lock?

There are two common ways to use monitor locks.

### A. Synchronized Method

```java
public synchronized void print() {
    System.out.println("Hello");
}
```

- Thread acquires the monitor lock of the current object (`this`).
- Executes the method.
- Releases the lock when the method exits.

For a static synchronized method, the monitor is associated with the corresponding `Class` object.

### B. Synchronized Block

```java
public void print() {

    synchronized (this) {
        System.out.println("Hello");
    }

}
```

- Thread acquires the monitor lock of `this`.
- Executes the synchronized block.
- Releases the lock when it exits the block.

The lock is released even if the block exits because of an exception.

---

## 3. Which Thread States Can Release a Monitor Lock?

**Important:** A thread state itself does not release a lock. Certain operations performed by the thread release the lock.

### A. BLOCKED

Does BLOCKED release the monitor lock?

No.

A BLOCKED thread is waiting to acquire a monitor lock. It does not own the lock it is waiting for.

Example:

```text
T1 = RUNNABLE (owns monitor lock)
T2 = BLOCKED  (waiting for monitor lock)
```

When T1 exits its synchronized block, it releases the lock.

Then T2 can acquire the lock and become RUNNABLE.

### B. WAITING using wait()

Does `wait()` release the monitor lock?

Yes.

Example:

```
synchronized (obj) {
    System.out.println("Before wait");
    obj.wait();
    System.out.println("After wait");
}
```

Execution:

1. T1 acquires the monitor lock of `obj`.
2. T1 calls `obj.wait()`.
3. T1 releases the monitor lock of `obj`.
4. T1 enters WAITING.
5. Another thread can acquire the same monitor lock.
6. Another thread calls `obj.notify()`.
7. T1 becomes eligible to continue.
8. T1 must reacquire the monitor lock before continuing.
9. T1 resumes execution after `wait()`.

**Important:** `wait()` releases only the monitor lock of the object on which it is called.

### C. TIMED_WAITING using sleep()

Does `sleep()` release the monitor lock?

No.

Example:

```
synchronized (obj) {
    Thread.sleep(3000);
}
```

Execution:

1. T1 acquires the monitor lock.
2. T1 calls `sleep(3000)`.
3. T1 enters TIMED_WAITING.
4. T1 still owns the monitor lock.
5. T2 cannot acquire the same monitor lock until T1 releases it.

### D. TIMED_WAITING using wait(timeout)

Does `wait(timeout)` release the monitor lock?

Yes.

Example:

```
synchronized (obj) {
    obj.wait(3000);
}
```

Execution:

1. T1 acquires the monitor lock.
2. T1 calls `wait(3000)`.
3. T1 releases the monitor lock.
4. T1 enters TIMED_WAITING.
5. It waits for notification or timeout.
6. When notified or timed out, it must reacquire the monitor lock before continuing.

### E. WAITING using join()

Does `join()` release the monitor lock?

No. It does not release arbitrary monitor locks held by the calling thread.

Example:

```
synchronized (obj) {
    t2.join();
}
```

If T1 calls `join()` while holding `obj`'s monitor, it continues holding that lock while waiting for T2 to finish.

This can cause deadlock if T2 needs the same lock to finish.

---

## 4. Difference Between wait(), sleep() and notify()

| Feature                          | wait()                           | sleep()         | notify()                          |
|----------------------------------|----------------------------------|-----------------|-----------------------------------|
| Purpose                          | Wait for another thread's action | Pause execution | Wake a waiting thread             |
| Thread state                     | WAITING                          | TIMED_WAITING   | Does not determine caller's state |
| Releases monitor lock?           | Yes                              | No              | No                                |
| Requires synchronized ownership? | Yes                              | No              | Yes                               |
| Belongs to                       | Object                           | Thread          | Object                            |

Important:

- `wait()` releases the object's monitor lock.
- `sleep()` does not release monitor locks.
- `notify()` does not immediately release the monitor lock.
- `notifyAll()` wakes all threads waiting on that object's monitor, but they must reacquire it before proceeding.

---

## 5. Understanding wait() and notify()

Example:

```
synchronized (obj) {
    obj.wait();
}
```

Another thread can notify it:

```
synchronized (obj) {
    obj.notify();
}
```

Execution flow:

```text
T1 acquires monitor lock
          |
          v
T1 calls wait()
          |
          v
T1 releases monitor lock
          |
          v
T1 enters WAITING
          |
          v
T2 acquires monitor lock
          |
          v
T2 calls notify()
          |
          v
T1 becomes eligible to wake up
          |
          v
T2 releases monitor lock
          |
          v
T1 reacquires monitor lock
          |
          v
T1 resumes execution
```

Important:

`notify()` does not immediately release the monitor lock.

The notifying thread must exit the synchronized block or method before the waiting thread can reacquire the lock.

---

## 6. Important Interview Points

1. Every Java object can be associated with a monitor lock.
2. A synchronized instance method uses the current object's monitor.
3. A static synchronized method uses the corresponding Class object's monitor.
4. Only one thread can own a particular monitor at a time.
5. BLOCKED means waiting to acquire a monitor lock.
6. BLOCKED does not release a monitor lock.
7. `wait()` releases the monitor lock of the object on which it is called.
8. `sleep()` does not release monitor locks.
9. `notify()` does not immediately release the monitor lock.
10. A waiting thread must reacquire the monitor lock before continuing.
11. `join()` does not release arbitrary monitor locks.
12. Exiting a synchronized block or method releases its monitor lock.

---

## 7. Final Summary

| Operation                            | Thread state         | Releases monitor lock? |
|--------------------------------------|----------------------|------------------------|
| Waiting to acquire synchronized lock | BLOCKED              | No                     |
| `obj.wait()`                         | WAITING              | Yes                    |
| `obj.wait(timeout)`                  | TIMED_WAITING        | Yes                    |
| `Thread.sleep()`                     | TIMED_WAITING        | No                     |
| `Thread.join()`                      | WAITING              | No arbitrary locks     |
| `Thread.join(timeout)`               | TIMED_WAITING        | No arbitrary locks     |
| Exiting synchronized block           | Depends on execution | Yes                    |
| `notify()`                           | Depends on caller    | No                     |

**Most Important Takeaway:**

- `wait()` releases the monitor lock.
- `sleep()` does not release the monitor lock.
- BLOCKED means waiting to acquire a monitor lock.
- `notify()` wakes a waiting thread but does not immediately release the lock.
- A thread must reacquire the monitor lock before continuing after `wait()`.