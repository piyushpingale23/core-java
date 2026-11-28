# Java Concurrency

## 1. What is Concurrency?

Concurrency means multiple threads can make progress during overlapping periods of time.

For example:

- Thread A processes a bank transaction.
- Thread B sends an email.
- Thread C processes another request.

All these threads can make progress without necessarily waiting for one another.

### Concurrency vs Parallelism

#### **1. Concurrency**

Concurrency means multiple tasks make progress during overlapping periods of time.

- Multiple tasks are in progress.
- CPU switches between threads (context switching) when needed.
- Tasks may execute by taking turns.
- They don't necessarily execute at the exact same time.

**Example:** One CPU core handling two threads.

#### **2. Parallelism**

Parallelism means multiple tasks are actually executing at the same time.

- Multiple threads execute simultaneously.
- Usually requires multiple CPU cores.
- Different threads can execute different tasks or the same type of task.

**Example:** Two CPU cores executing two threads simultaneously.

---

## 2. What is a Race Condition?

A race condition occurs when multiple threads access and modify shared data concurrently, and the result depends on the order of execution.

### Example

```java
private int count = 0;

public void increment() {
    count++;
}
```

Suppose two threads execute `increment()` simultaneously.

Initial value:

```text
count = 0
```

| Step | Thread A     | Thread B     |
|------|--------------|--------------|
| 1    | Reads 0      |              |
| 2    |              | Reads 0      |
| 3    | Calculates 1 |              |
| 4    |              | Calculates 1 |
| 5    | Writes 1     |              |
| 6    |              | Writes 1     |

Expected count = 2

Actual count = 1

One increment is lost.

This is called a **Race Condition**.

---

## 3. Why is count++ Not Atomic?

Although `count++` looks like one operation, internally it involves three steps.

```
count++;
```

Conceptually:

```
int temp = count;  // Read current value
temp = temp + 1;   // Increment value
count = temp;      // Write updated value
```

These steps are not executed as one indivisible operation.

Therefore, multiple threads can interfere with each other.

**Remember:** A single Java statement is not necessarily an atomic operation.

---

## 4. What is Atomicity?

Atomicity means an operation happens as one indivisible unit.

Either the operation completes successfully, or another thread cannot observe or interfere with its partial execution.

Example:

```
AtomicInteger count = new AtomicInteger(0);
count.incrementAndGet();
```

The increment is performed atomically.

Multiple threads can safely increment the same `AtomicInteger` without losing updates.

---

## 5. How to Achieve Thread Safety?

We can use different mechanisms to protect shared mutable data.

### 5.1 Lock-Based Mechanism

In a lock-based mechanism, a thread acquires a lock before accessing the critical section.

Example using `synchronized`:

```java
private int count = 0;

public synchronized void increment() {
    count++;
}
```

How it works:

1. Thread A acquires the object's monitor lock.
2. Thread A executes `count++`.
3. Thread B tries to enter the synchronized method and must wait.
4. Thread A completes and releases the lock.
5. Thread B acquires the lock and executes `count++`.

Now the count is updated safely.

Other lock-based mechanisms:

- `ReentrantLock`
- `ReadWriteLock`
- `StampedLock`

### 5.2 Lock-Free Mechanism

In a lock-free mechanism, threads use atomic operations instead of acquiring traditional locks.

Example:

```java
private AtomicInteger count = new AtomicInteger(0);

public void increment() {
    count.incrementAndGet();
}
```

How it works:

1. Thread A reads the current value.
2. Thread B also reads the current value.
3. Both attempt to update it using CAS.
4. One thread succeeds.
5. The other thread's CAS fails because the value has changed.
6. The failed thread retries using the latest value.

No traditional lock is required.

---

## 6. What is CAS?

CAS stands for **Compare-And-Swap** or Compare-And-Set.

It is an atomic operation that updates a value only if the current value matches the expected value.

CAS works with three values:

1. Memory location – where the value is stored.
2. Expected value – what the thread believes the current value should be.
3. New value – the value the thread wants to store.

Conceptually:

```
CAS(memoryLocation, expectedValue, newValue);
```

Example:

```text
Current value = 10
Expected value = 10
New value = 11
```

If the current value is still 10:

```text
CAS succeeds
Current value = 11
```

If another thread has already changed the value:

```text
CAS fails
```

The thread must retry using the latest value.

---

## 7. What is AtomicInteger?

Java provides atomic classes in the `java.util.concurrent.atomic` package.

Examples:

- `AtomicInteger`
- `AtomicLong`
- `AtomicBoolean`
- `AtomicReference`

Example:

```java
import java.util.concurrent.atomic.AtomicInteger;

public class Counter {
    private AtomicInteger count = new AtomicInteger(0);
    public void increment() {
        count.incrementAndGet();
    }
    public int getCount() {
        return count.get();
    }
}
```

Important methods:

| Method                              | Purpose                                |
|-------------------------------------|----------------------------------------|
| `get()`                             | Returns current value                  |
| `set(value)`                        | Sets a value                           |
| `incrementAndGet()`                 | Increments and returns updated value   |
| `getAndIncrement()`                 | Returns old value, then increments     |
| `compareAndSet(expected, newValue)` | Updates only if expected value matches |

---

## 8. Lock-Based vs Lock-Free Mechanism

| Feature         | Lock-Based                      | Lock-Free                            |
|-----------------|---------------------------------|--------------------------------------|
| Mechanism       | Acquire and release lock        | CAS and other atomic operations      |
| Thread blocking | Possible                        | No lock-based blocking               |
| Waiting         | Threads may wait for lock       | Threads may retry                    |
| Deadlock        | Possible                        | Traditional lock deadlock is avoided |
| Starvation      | Possible                        | Individual threads can still starve  |
| Example         | `synchronized`, `ReentrantLock` | `AtomicInteger`, `AtomicReference`   |

---

## 9. What is the ABA Problem?

ABA is a problem associated with CAS.

Suppose:

1. Thread A reads value 10.
2. Thread B changes value from 10 to 20.
3. Thread B changes value from 20 back to 10.
4. Thread A executes CAS, expecting 10.
5. CAS succeeds because the current value is again 10.

Thread A cannot identify that the value changed in between.

This is called the **ABA Problem**.

### Solution

Use a version number along with the value.

```text
Initial: 10, Version 1
Changed: 20, Version 2
Changed: 10, Version 3
```

Although the value is again 10, its version has changed.

Java provides `AtomicStampedReference` to support this approach.

---

## 10. AtomicInteger and Distributed Systems

An important distinction:

**AtomicInteger works only within a single JVM process.**

Suppose we deploy a Spring Boot application on two servers:

```text
Server 1 (JVM 1)
AtomicInteger = 100

Server 2 (JVM 2)
AtomicInteger = 100
```

Both servers have independent memory.

Updating the AtomicInteger on Server 1 does not update the value on Server 2.

For distributed systems, we need shared coordination mechanisms.

| Requirement                                     | Possible Solution                          |
|-------------------------------------------------|--------------------------------------------|
| Thread safety inside one JVM                    | AtomicInteger, locks                       |
| Shared account balance                          | Database transactions and locking          |
| Distributed counter                             | Redis atomic operations                    |
| Distributed locking                             | Redis or database-based locking            |
| Multiple application instances updating records | Optimistic or pessimistic database locking |

---

## 11. Quick Revision

| Concept                 | Remember                                                |
|-------------------------|---------------------------------------------------------|
| Concurrency             | Multiple tasks make progress during overlapping periods |
| Race Condition          | Result depends on thread execution order                |
| Atomicity               | Operation executes as one indivisible unit              |
| Critical Section        | Code accessing shared data that needs protection        |
| Lock-Based              | Threads coordinate using locks                          |
| Lock-Free               | Threads coordinate using atomic operations              |
| CAS                     | Compares expected value and conditionally updates it    |
| AtomicInteger           | Provides atomic operations on an integer                |
| ABA Problem             | Value changes from A to B and back to A                 |
| Distributed Concurrency | Requires coordination across multiple JVM instances     |

## Final Takeaway

- Multiple threads accessing shared mutable data can cause race conditions.
- We use locks or atomic operations to maintain thread safety.
- `count++` is not atomic because it involves reading, calculating, and writing.
- `AtomicInteger` provides atomic operations using CAS-based mechanisms.
- CAS avoids traditional lock acquisition but may require retries.
- AtomicInteger works within one JVM, not across multiple application servers.
