# Locking Strategies

Locking strategies are used to handle concurrent access to shared data and prevent incorrect updates when multiple transactions execute simultaneously.

There are two major locking strategies:

1. Pessimistic Locking
2. Optimistic Locking

## 1. Pessimistic Locking

**Pessimistic locking assumes that conflicts are likely to happen.**

It acquires a database lock before modifying the data. Other transactions must wait until the lock is released.

### Example: Bank Account

Initial balance = ₹10,000.

- User A wants to withdraw ₹7,000.
- User B wants to withdraw ₹5,000.

**Execution flow:**

1. User A starts a transaction and acquires a lock on the account.
2. User A reads the balance: ₹10,000.
3. User B tries to access the same account but must wait.
4. User A withdrawals ₹7,000.
5. New balance = ₹3,000.
6. User A commits the transaction and releases the lock.
7. User B acquires the lock and reads the latest balance: ₹3,000.
8. User B tries to withdraw ₹5,000 but gets insufficient balance.

### SQL Example

```sql
BEGIN;

SELECT balance
FROM account
WHERE account_id = 101
FOR UPDATE;

UPDATE account
SET balance = balance - 7000
WHERE account_id = 101;

COMMIT;
```

`SELECT FOR UPDATE` acquires a database row lock.

**When to use:**

- When conflicts are frequent.
- Bank transactions.
- Inventory management.
- Booking the last available seat.

## 2. Optimistic Locking

**Optimistic locking assumes that conflicts are unlikely to happen.**

It does not acquire an exclusive lock before reading the data. Instead, it checks whether someone modified the data before updating it.

It generally uses a `version` column.

### Example: Bank Account

Initial data:

| Account ID | Balance | Version |
|------------|--------:|--------:|
| 101        | ₹10,000 |       1 |

**Execution flow:**

1. User A reads balance ₹10,000, version 1.
2. User B also reads balance ₹10,000, version 1.
3. User A withdrawal ₹7,000.
4. User A updates the balance to ₹3,000 and version to 2.
5. User B tries to update using version 1.
6. Database checks the version.
7. Current version is 2, not 1.
8. User B's update fails because the data was modified by another transaction.

### SQL Example

```sql
UPDATE account
SET balance = 3000,
    version = version + 1
WHERE account_id = 101
AND version = 1;
```

If the version doesn't match, zero rows are updated.

### Spring Boot / JPA Example

```java
@Entity
public class Account {

    @Id
    private Long accountId;

    private double balance;

    @Version
    private Integer version;
}
```

`@Version` enables optimistic locking in JPA.

**When to use:**

- When conflicts are infrequent.
- User profile updates.
- Product information updates.
- Applications with many reads and fewer concurrent updates.

## 3. Difference Between Pessimistic and Optimistic Locking

| Pessimistic                              | Optimistic                         |
|------------------------------------------|------------------------------------|
| Assumes conflicts are frequent           | Assumes conflicts are rare         |
| Locks data before modification           | Checks for conflicts during update |
| Other transactions may wait              | Conflicting updates fail           |
| Usually doesn't require a version column | Typically uses a version column    |
| Can reduce concurrency                   | Generally allows more concurrency  |

## 4. Important Points

1. `@Transactional` does not automatically enable pessimistic locking.
2. Pessimistic locking can be implemented using `SELECT FOR UPDATE`.
3. Optimistic locking can be implemented using `@Version` in JPA.
4. Optimistic locking does not automatically retry failed transactions.
5. Database locks and Java `synchronized` monitor locks are different.
6. Choose the strategy based on how frequently concurrent updates happen.

## 5. Remember

- **Pessimistic:** Lock first, then update.
- **Optimistic:** Read first, check version, then update.

**Simple rule:**

- Frequent conflicts → Consider Pessimistic Locking.
- Infrequent conflicts → Consider Optimistic Locking.