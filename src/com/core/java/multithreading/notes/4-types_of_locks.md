# Types of Locks

Java provides different locking mechanisms to control how multiple threads access shared resources.

Locks only control access to the shared resource.

## 1. Reentrant Lock

A **ReentrantLock** allows the same thread to acquire the same lock multiple times without getting blocked by itself.

### How does it work?

- A thread acquires the lock.
- The same thread can acquire that lock again.
- The lock maintains a hold count.
- The thread must release the lock the same number of times it acquired it.

### Example

```java
ReentrantLock lock = new ReentrantLock();

public void methodA() {
    lock.lock();

    try {
        methodB();
    } finally {
        lock.unlock();
    }
}

public void methodB() {
    lock.lock();

    try {
        System.out.println("Inside methodB");
    } finally {
        lock.unlock();
    }
}
```

### Execution

1. `methodA()` acquires the lock. Hold count = 1.
2. `methodB()` acquires the same lock from the same thread. Hold count = 2.
3. `methodB()` releases the lock. Hold count = 1.
4. `methodA()` releases the lock. Hold count = 0.
5. The lock becomes available to other threads.
6. **A&#x20;**`ReentrantLock` object allows only one thread at a time to acquire its lock.

**Important:**

- Only the owning thread can unlock it.
- Always release the lock in a `finally` block.

## 2. ReadWriteLock

ReadWriteLock provides two types of locks:

1. **Shared Lock (Read Lock):** Multiple threads can read simultaneously.
2. **Exclusive Lock (Write Lock):** Only one thread can write, and no other thread can hold a read or write lock simultaneously.

### How does it work?

| Existing lock     | New read lock | New write lock |
|-------------------|---------------|----------------|
| Shared (Read)     | Allowed       | Blocked        |
| Exclusive (Write) | Blocked       | Blocked        |

### Example

Consider a shared employee record.

- Thread A acquires a read lock.
- Thread B can also acquire a read lock.
- Thread C wants to update the employee record, so it needs a write lock.
- Thread C must wait until both readers release their locks.
- Once Thread C acquires the write lock, no other thread can read or write until it releases the lock.

### When to use?

Use ReadWriteLock when:

- Multiple threads frequently read shared data.
- Writes happen less frequently.
- You want to allow concurrent reads while protecting writes.

## 3. StampedLock

StampedLock provides three locking modes:

1. **Read Lock:** Multiple threads can read.
2. **Write Lock:** Only one thread can write.
3. **Optimistic Read:** Allows reading without acquiring a traditional read lock.

### How does it work?

Suppose multiple threads are accessing an account balance.

**Scenario: Optimistic Read**

1. Thread A starts reading the account balance using an optimistic read.
2. It does not acquire a traditional read lock.
3. Meanwhile, Thread B may acquire a write lock and update the balance.
4. Thread A validates its read using the stamp.
5. If no write occurred during the read, the data is considered valid.
6. If a write occurred, Thread A must read again using a proper read lock.

### Example

```
class StampedLockExample {
    StampedLock lock = new StampedLock();
    long stamp = lock.tryOptimisticRead();
    double balance = account.getBalance();
     if (!lock.validate(stamp)) {
        stamp = lock.readLock();
        try {
            balance = account.getBalance();
        } finally {
            lock.unlockRead(stamp);
        }
    }
}

```

**Important:**

- Optimistic read does not block a writer.
- Always validate the stamp before trusting the read.
- StampedLock is not reentrant.
- It supports read, write, and optimistic read operations.

### When to use?

Use StampedLock when:

- Reads happen frequently.
- Writes happen occasionally.
- You want to reduce blocking during read operations.

## 4. Semaphore

A Semaphore controls how many threads can access a particular resource simultaneously.

Unlike the locks above, it does not necessarily provide exclusive access.

It works using **permits**.

### How does it work?

Suppose we have a resource that allows only two threads at a time.

```java
Semaphore semaphore = new Semaphore(2);
```

Here, the semaphore has two permits.

Execution:

1. Thread A acquires one permit. Available permits = 1.
2. Thread B acquires one permit. Available permits = 0.
3. Thread C tries to acquire a permit and must wait.
4. Thread A releases its permit. Available permits = 1.
5. Thread C can now acquire the available permit.

### Example

```java
Semaphore semaphore = new Semaphore(2);

public void accessResource() {
    try {
        semaphore.acquire();
        System.out.println("Accessing resource");

    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    } finally {
        semaphore.release();
    }
}
```

### Types of Semaphore

- **Binary Semaphore:** Has one permit. Allows one thread at a time.
- **Counting Semaphore:** Has multiple permits. Allows a limited number of threads simultaneously.

### When to use?

Use Semaphore when:

- You want to limit concurrent access to a resource.
- You have a limited number of database connections or external API slots.
- You want to control how many threads execute a particular operation simultaneously.

---

## Quick Comparison

| Lock          | Main purpose                                         |
|---------------|------------------------------------------------------|
| ReentrantLock | Same thread can acquire the same lock multiple times |
| ReadWriteLock | Multiple readers, but only one exclusive writer      |
| StampedLock   | Read/write locking with optimistic reads             |
| Semaphore     | Controls the number of threads accessing a resource  |

## Important Difference

- **ReentrantLock, ReadWriteLock and StampedLock:** Provide locking mechanisms for shared data.
- **Semaphore:** Controls access using permits; it is not strictly an ownership-based lock.

These mechanisms are part of Java concurrency utilities and are available in the `java.util.concurrent` and `java.util.concurrent.locks` packages.
