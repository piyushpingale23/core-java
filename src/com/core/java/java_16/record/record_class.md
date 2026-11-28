
# Record Classes in Java

## 1. What Is a Record Class?

A **Record Class** is a special type of class introduced in Java 16 to simplify the creation of data carrier classes.

It reduces boilerplate code by automatically generating:

- Private final fields.
- Canonical constructor.
- Accessor methods.
- `equals()`.
- `hashCode()`.
- `toString()`.

### Why Do We Need Record Classes?

Before Records, we had to write constructors, getter methods, and common Object methods manually in POJO classes.

**Normal POJO:**

```java
public final class User {
    private final String name;
    private final int age;
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
}
```

**Equivalent Record:**

```java
public record User(String name, int age) {
}
```

The Record provides the common functionality automatically.

**Main purpose:** Reduce boilerplate code when creating data carrier classes such as DTOs, API request/response objects, and query result objects.

---

## 2. Record Class Declaration

### Syntax

```java
record RecordName(Type field1, Type field2) {
}
```

### Example

```java
public record User(String name, int age) {
}
```

Here:

- `record` is the keyword used to declare a Record.
- `User` is the Record class name.
- `String name` and `int age` are called Record Components.

---

## 3. Record Is Implicitly Final

A Record class is implicitly `final`.

It means another class cannot extend a Record class.

```java
record User(String name, int age) {
}

// Compilation error
class Employee extends User {
}
```

**Important:**

- A Record is implicitly final.
- We cannot explicitly declare a Record as `final`, `abstract`, or `sealed`.
- A Record cannot be extended by another class.

---

## 4. Record Inheritance

Every Record implicitly extends the `java.lang.Record` class.

```text
       java.lang.Object
              |
              v
       java.lang.Record
              |
              v
             User
           (record)
```

Because Java supports single class inheritance, a Record cannot extend another class.

However, a Record can implement one or multiple interfaces.

### Example

```java
interface Printable {
    void print();
}

interface Serializable {
}

record User(String name, int age)
        implements Printable, Serializable {

    @Override
    public void print() {
        System.out.println(name);
    }
}
```

**Remember:**

- Every Record extends `java.lang.Record`.
- A Record cannot extend another class.
- A Record can implement multiple interfaces.

---

## 5. Record Components

Consider:

```java
public record User(String name, int age) {
}
```

`name` and `age` are called Record Components.

Java automatically creates corresponding fields:

```java
private final String name;
private final int age;
```

### Important Rules

1. Record component fields are implicitly `private` and `final`.
2. Their values are initialized through the constructor.
3. They cannot be reassigned after construction.
4. Accessor methods are automatically generated using component names.

```
User user = new User("Piyush", 25);
System.out.println(user.name());
System.out.println(user.age());
```

Notice that Record accessor methods do not use the `get` prefix.

### Can We Declare Additional Instance Fields?

No. A Record cannot declare additional non-static instance fields.

```java
public record User(String name, int age) {
    // Compilation error
    private String email;
}
```

### Can We Declare Static Fields?

Yes. Static fields are allowed because they belong to the class, not individual Record objects.

```java
public record User(String name, int age) {
    static String company = "ABC Technologies";
    static final String COUNTRY = "India";
}
```

Static fields do not change the final nature of Record components.

**Note:** A mutable static field can still be modified. Record classes provide shallow immutability, not complete immutability.

---

## 6. Canonical Constructor

A **Canonical Constructor** is a constructor whose parameters match all Record components in their declaration order and types.

Consider:

```java
public record User(String name, int age) {
}
```

Java automatically generates a constructor equivalent to:

```java
public User(String name, int age) {
    this.name = name;
    this.age = age;
}
```

This constructor initializes all Record components.

### Is the Canonical Constructor Public?

Its accessibility depends on the accessibility of the Record.

| Record declaration                 | Canonical constructor  |
|------------------------------------|------------------------|
| `public record User(...)`          | Must be public         |
| Package-private `record User(...)` | Can be package-private |

The canonical constructor cannot be less accessible than its Record class.

### Can We Define the Canonical Constructor Manually?

Yes.

```java
public record User(String name, int age) {
    public User(String name, int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Invalid age");
        }
        this.name = name;
        this.age = age;
    }
}
```

We can use it to validate Record component values.

---

## 7. Compact Constructor

A Compact Constructor is a shorter way to declare the canonical constructor.

```java
public record User(String name, int age) {
    public User {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }
}
```

**Important:**

- We do not declare constructor parameters again.
- We do not manually assign component fields.
- Java automatically assigns the component values after the constructor completes successfully.
- We can perform validation before that assignment.

---

## 8. Additional Constructors

We can define constructors with different parameters in a Record class.

These are called additional or non-canonical constructors.

However, a non-canonical constructor must delegate to another constructor using `this()`.

### Example

```java
public record User(String name, int age) {

    // Additional constructor
    public User(String name) {
        this(name, 18);
    }
}
```

Here:

- `User(String name, int age)` is the Canonical Constructor.
- `User(String name)` is the Additional Constructor.
- The additional constructor calls the canonical constructor using `this()`.

**Important:** A non-canonical constructor must ultimately delegate to the canonical constructor.

---

## 9. Methods in Record Classes

A Record can contain both static and instance methods.

### Static Method

A static method belongs to the Record class.

```java
public record User(String name, int age) {
    public static void displayInfo() {
        System.out.println("User Record");
    }
}
```

Access it using the class name:

```
User.displayInfo();
```

### Instance Method

An instance method belongs to a Record object.

```java
public record User(String name, int age) {
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
```

Access it using an object:

```
User user = new User("Piyush", 25);
user.display();
```

---

## 10. Important Rules and Restrictions

1. Record classes were introduced as a standard feature in Java 16.
2. Every Record is implicitly `final`.
3. Every Record extends `java.lang.Record`.
4. A Record cannot extend another class.
5. A Record can implement multiple interfaces.
6. Record components are implicitly `private final`.
7. Additional non-static instance fields are not allowed.
8. Static fields and static methods are allowed.
9. Instance methods are allowed.
10. Java automatically generates the canonical constructor and common Object methods.
11. Additional constructors are allowed, but must delegate using `this()`.
12. Nested Records are implicitly static.
13. Record classes provide shallow immutability.

---

## 11. Quick Revision

| Concept                    | Explanation                                 |
|----------------------------|---------------------------------------------|
| Record                     | Special class for data carriers             |
| `record`                   | Keyword used to declare a Record            |
| Final                      | Record is implicitly final                  |
| Parent class               | `java.lang.Record`                          |
| Interfaces                 | Can implement multiple interfaces           |
| Components                 | Private and final                           |
| Additional instance fields | Not allowed                                 |
| Static fields              | Allowed                                     |
| Canonical constructor      | Accepts all components in declaration order |
| Compact constructor        | Short form of canonical constructor         |
| Additional constructor     | Must delegate using `this()`                |
| Accessor methods           | Generated using component names             |
| Static methods             | Allowed                                     |
| Instance methods           | Allowed                                     |
| Nested Record              | Implicitly static                           |

### Key Takeaway

A **Record Class** is an implicitly final class that extends `java.lang.Record` and is designed primarily for carrying data.

Java automatically generates common methods and a canonical constructor, while allowing additional constructors, static members, instance methods, interfaces, and nested types.
