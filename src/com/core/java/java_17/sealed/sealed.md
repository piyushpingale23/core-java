
# Sealed Classes in Java 17

## 1. What Are Sealed Classes?

A **sealed class** or **sealed interface** restricts which classes or interfaces are allowed to extend or implement it.

Sealed classes became a permanent feature in **Java 17**.

They are useful when we want to control inheritance and allow only a specific set of subclasses.

```java
sealed class Vehicle permits Car, Bike, Truck {
}

final class Car extends Vehicle {
}

final class Bike extends Vehicle {
}

final class Truck extends Vehicle {
}
```

Here, only `Car`, `Bike`, and `Truck` can directly extend `Vehicle`.

An unlisted class, such as `Bus`, cannot directly extend `Vehicle`.

---

## 2. Why Do We Need Sealed Classes?

In normal inheritance, any class can extend a non-final class, subject to Java's access rules.

```java
class Vehicle {
}

class Car extends Vehicle {
}

class Bike extends Vehicle {
}

// This is also allowed with normal inheritance.
class Bus extends Vehicle {
}
```

If our application should support only specific vehicle types, unrestricted inheritance can introduce unwanted subclasses.

**Sealed classes solve this problem by controlling which classes can directly inherit from a parent class.**

---

## 3. Understanding `sealed` and `permits`

- `sealed`: Declares that inheritance is restricted.
- `permits`: Specifies which classes are allowed to directly extend the sealed class.

```java
sealed class Vehicle permits Car, Bike {
}

final class Car extends Vehicle {
}

final class Bike extends Vehicle {
}
```

The compiler prevents any unlisted class from directly extending `Vehicle`.

**Note:** The `permits` clause can be omitted when the permitted subclasses are declared in the same compilation unit. Java can infer them.

---

## 4. Three Permitted Subclass Modifiers

Every direct subclass of a sealed class must declare one of these three modifiers:

1. `final`
2. `sealed`
3. `non-sealed`

### 4.1 `final` – Stops Further Inheritance

A final class cannot be extended by another class.

```java
sealed class Vehicle permits Car {
}

final class Car extends Vehicle {
}

// Compilation error: Car is final.
class SportsCar extends Car {
}
```

### 4.2 `sealed` – Continues Controlled Inheritance

A sealed subclass can permit specific classes to extend it.

```java
sealed class Vehicle permits Car {
}

sealed class Car extends Vehicle permits SportsCar {
}

final class SportsCar extends Car {
}
```

Only `SportsCar` is permitted to directly extend `Car`.

### 4.3 `non-sealed` – Opens Further Inheritance

A non-sealed subclass allows unrestricted inheritance below that class.

```java
sealed class Vehicle permits Car {
}

non-sealed class Car extends Vehicle {
}

class SportsCar extends Car {
}

class RacingCar extends Car {
}
```

Both `SportsCar` and `RacingCar` can extend `Car`.

However, unrelated classes still cannot directly extend `Vehicle`.

---

## 5. Understanding the Inheritance Hierarchy

```text
                 Vehicle (sealed)
                       |
          +------------+------------+
          |            |            |
          v            v            v
       Car            Bike         Truck
      (final)        (sealed)    (non-sealed)
                       |            |
                 +-----+-----+      +--------+
                 |           |      |        |
                 v           v      v        v
              SportsBike  RacingBike Bus   ElectricTruck
               (final)     (final)
```

- `Car (final)`: No further inheritance.
- `Bike (sealed)`: Only permitted subclasses can extend it.
- `Truck (non-sealed)`: Further inheritance is unrestricted.

---

## 6. Sealed Classes vs Sealed Interfaces

Sealed inheritance works with both classes and interfaces.

### Sealed Class

```java
sealed class Vehicle permits Car, Bike {
}

final class Car extends Vehicle {
}

final class Bike extends Vehicle {
}
```

### Sealed Interface

```java
sealed interface Vehicle permits Car, Bike {
}

final class Car implements Vehicle {
}

final class Bike implements Vehicle {
}
```

**When to use:**

- Sealed class: When subclasses need a common parent with shared state or implementation.
- Sealed interface: When multiple permitted types need to follow a common contract.

---

## 7. Important Rules and Restrictions

1. Sealed classes and interfaces were finalized in **Java 17**.
2. Only permitted types can directly extend or implement a sealed type.
3. Every permitted direct subclass must be `final`, `sealed`, or `non-sealed`.
4. Permitted subclasses must belong to the same named module, or the same package when using an unnamed module.
5. A sealed class can also be `abstract`.
6. `non-sealed` opens only its own inheritance branch, not the original sealed parent.
7. Sealed classes restrict inheritance; they do not make objects immutable.

---

## 8. Sealed Classes and Pattern Matching

Sealed classes work well with pattern matching and switch expressions.

Because a sealed type has a known set of permitted subclasses, Java can check whether all possible cases are handled.

This is particularly useful with pattern matching for `switch` in Java 21.

---

## 9. Summary

| Keyword      | Meaning                                          |
|--------------|--------------------------------------------------|
| `sealed`     | Restricts inheritance                            |
| `permits`    | Declares allowed direct subclasses               |
| `final`      | Stops further inheritance                        |
| `sealed`     | Continues controlled inheritance                 |
| `non-sealed` | Allows unrestricted inheritance below that class |

**Key takeaway:**

- Normal class: Inheritance is generally unrestricted.
- Sealed class: Only permitted classes can directly extend it.
- Final class: No class can extend it.

Sealed classes provide controlled inheritance and help maintain a well-defined class hierarchy.
