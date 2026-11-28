# Java Reflection API

## 1. What is Reflection in Java?

Reflection is a Java API that allows us to inspect and manipulate classes, interfaces, constructors, methods, and fields at runtime.

Normally, Java code accesses classes and their members directly. Using Reflection, we can dynamically discover class information and perform operations on its members without knowing all the details at compile time.

Reflection is mainly available through the `java.lang.reflect` package and the `java.lang.Class` class.

### What can we do using Reflection?

- Inspect class information at runtime.
- Retrieve class fields and their data types.
- Retrieve methods and their parameters and return types.
- Retrieve constructors and their access modifiers.
- Create objects dynamically.
- Invoke methods dynamically.
- Read and modify field values.
- Access private members by suppressing access checks, where permitted.

### Where is Reflection used?

- **Spring Framework:** Dependency Injection, bean creation, and annotation processing.
- **Hibernate:** Entity inspection and field/property access.
- **JUnit:** Discovering and executing test methods.
- **Serialization:** Inspecting object fields during serialization and deserialization.
- **Dynamic Class Loading:** Loading classes using their names at runtime.
- **Plugin Architecture:** Discovering and loading implementations dynamically.

---

## 2. Important Reflection Classes

Reflection primarily uses the following classes:

| Class         | Purpose                                                    |
|---------------|------------------------------------------------------------|
| `Class`       | Represents a class or interface at runtime.                |
| `Field`       | Represents a field (instance variable or static variable). |
| `Method`      | Represents a method of a class.                            |
| `Constructor` | Represents a constructor of a class.                       |
| `Modifier`    | Provides information about access and other modifiers.     |

### Relationship between Reflection classes

- `Class` is the entry point for Reflection.
- A `Class` object provides access to its fields, methods, and constructors.
- `Field` provides information about and access to fields.
- `Method` provides information about and access to methods.
- `Constructor` provides information about and access to constructors.
- `Modifier` helps identify whether a member is public, private, static, final, and so on.

---

## 3. How to Obtain a Class Object

The `Class` class represents class metadata at runtime.

There are three common ways to obtain a `Class` object.

### 3.1 Using `Class.forName()`

- Loads a class using its fully qualified class name.
- The class name is provided as a String.
- Useful when the class name is available dynamically at runtime.
- By default, `Class.forName(String)` initializes the class if it has not already been initialized.
- It can throw `ClassNotFoundException` if the class cannot be found.

### 3.2 Using `.class`

- Obtains the Class object using the class name directly.
- Does not require an object instance.
- The class must be known at compile time.
- Does not, by itself, trigger class initialization.

### 3.3 Using `getClass()`

- Obtains the runtime class of an existing object.
- Useful when the actual object type is not known in advance.
- Every Java object inherits this method from `Object`.

### Difference between the three approaches

| Feature             | `Class.forName()`          | `.class`   | `getClass()`                 |
|---------------------|----------------------------|------------|------------------------------|
| Input               | Fully qualified class name | Class name | Existing object              |
| Requires object?    | No                         | No         | Yes                          |
| Class name dynamic? | Yes                        | No         | Not required                 |
| Initializes class?  | Yes, by default            | No         | No additional initialization |
| Return type         | `Class<?>`                 | `Class`    | `Class<?>`                   |

### Important: Class Object in JVM

- JVM maintains a `Class` object for each loaded class and interface for a particular defining class loader.
- Multiple objects created from the same class share the same `Class` object.
- The `Class` object is a Java object and is available on the heap.
- In HotSpot JVM, class metadata is primarily maintained in native Metaspace.
- Class metadata and the Java `Class` object are related but are not the same thing.

---

## 4. Reflection on Classes

After obtaining a `Class` object, we can inspect the class structure and metadata.

### Important Class methods

| Method                      | Purpose                                                  |
|-----------------------------|----------------------------------------------------------|
| `getName()`                 | Returns the fully qualified class name.                  |
| `getSimpleName()`           | Returns the class name without the package.              |
| `getPackageName()`          | Returns the package name.                                |
| `getSuperclass()`           | Returns the immediate parent class.                      |
| `getInterfaces()`           | Returns interfaces directly implemented by the class.    |
| `getModifiers()`            | Returns the class modifiers.                             |
| `getDeclaredFields()`       | Returns all fields declared directly in the class.       |
| `getDeclaredMethods()`      | Returns all methods declared directly in the class.      |
| `getDeclaredConstructors()` | Returns all constructors declared directly in the class. |

### Understanding class metadata

Using Reflection, we can inspect:

- Class name and package.
- Parent class and implemented interfaces.
- Access modifiers.
- Fields and their data types.
- Methods and their signatures.
- Constructors and their parameters.

---

## 5. Reflection on Fields

A field represents a variable declared inside a class.

Using the `Field` class, we can inspect, read, and modify fields at runtime.

### Important Field methods

| Method                   | Purpose                                                                                   |
|--------------------------|-------------------------------------------------------------------------------------------|
| `getFields()`            | Returns public fields, including inherited public fields.                                 |
| `getDeclaredFields()`    | Returns all fields declared directly in the class, regardless of access modifier.         |
| `getField(name)`         | Retrieves a specific public field, including an inherited public field.                   |
| `getDeclaredField(name)` | Retrieves a specific field declared directly in the class, regardless of access modifier. |
| `getName()`              | Returns the field name.                                                                   |
| `getType()`              | Returns the field data type.                                                              |
| `getModifiers()`         | Returns the field modifiers.                                                              |
| `get(object)`            | Reads the field value from an object.                                                     |
| `set(object, value)`     | Modifies the field value of an object.                                                    |
| `setAccessible(true)`    | Attempts to suppress Java language access checks.                                         |

### Difference between `getFields()` and `getDeclaredFields()`

| Feature                          | `getFields()` | `getDeclaredFields()` |
|----------------------------------|---------------|-----------------------|
| Public fields                    | Yes           | Yes                   |
| Private fields                   | No            | Yes                   |
| Protected fields                 | No            | Yes                   |
| Default-access fields            | No            | Yes                   |
| Inherited public fields          | Yes           | No                    |
| Fields declared in current class | Public only   | All access modifiers  |

### Reading and modifying field values

- `Field.get(object)` is used to retrieve a field value dynamically.
- `Field.set(object, value)` is used to modify a field value dynamically.
- Both methods work with instance fields and static fields.
- For static fields, the target object is `null`.
- Primitive values are boxed when returned through `Field.get()`.
- Typed getter methods such as `getInt()`, `getBoolean()`, and `getLong()` are also available.

### Understanding `setAccessible(true)`

- Java normally enforces access modifiers such as private, protected, and public.
- Reflection also follows Java access-control rules.
- `setAccessible(true)` requests suppression of the normal language access checks.
- It is commonly used to access private fields or methods.
- It is generally unnecessary for members that are already accessible.
- Java module boundaries can prevent access suppression.
- In restricted cases, it may throw `InaccessibleObjectException`.

### Important distinction

`getDeclaredField()` only retrieves field metadata. It does not automatically provide permission to read or modify an inaccessible field.

---

## 6. Reflection on Methods

A method represents a behavior or operation defined inside a class.

Using the `Method` class, we can inspect and invoke methods dynamically.

### Important Method APIs

| Method                                    | Purpose                                                                            |
|-------------------------------------------|------------------------------------------------------------------------------------|
| `getMethods()`                            | Returns public methods, including inherited public methods.                        |
| `getDeclaredMethods()`                    | Returns all methods declared directly in the class, regardless of access modifier. |
| `getMethod(name, parameterTypes)`         | Retrieves a specific public method, including inherited public methods.            |
| `getDeclaredMethod(name, parameterTypes)` | Retrieves a specific method declared directly in the class.                        |
| `getName()`                               | Returns the method name.                                                           |
| `getReturnType()`                         | Returns the method's return type.                                                  |
| `getParameterTypes()`                     | Returns the method parameter types.                                                |
| `getParameterCount()`                     | Returns the number of parameters.                                                  |
| `getModifiers()`                          | Returns the method modifiers.                                                      |
| `invoke(object, args)`                    | Invokes the method dynamically.                                                    |
| `setAccessible(true)`                     | Attempts to suppress Java language access checks.                                  |

### Difference between `getMethods()` and `getDeclaredMethods()`

| Feature                           | `getMethods()` | `getDeclaredMethods()` |
|-----------------------------------|----------------|------------------------|
| Public methods                    | Yes            | Yes                    |
| Private methods                   | No             | Yes                    |
| Protected methods                 | No             | Yes                    |
| Default-access methods            | No             | Yes                    |
| Inherited public methods          | Yes            | No                     |
| Methods declared in current class | Public only    | All access modifiers   |

### Understanding `Method.invoke()`

`Method.invoke()` is used to execute a method dynamically.

Its important characteristics are:

- The first argument represents the target object.
- Remaining arguments represent the method parameters.
- For instance methods, the target object must be provided.
- For static methods, the target object can be `null`.
- The return value is of type `Object`.
- If the invoked method returns `void`, the result is `null`.
- Exceptions thrown by the invoked method are generally wrapped in `InvocationTargetException`.

### Invoking private methods

- Private methods can be retrieved using `getDeclaredMethod()`.
- Access checks may need to be suppressed using `setAccessible(true)`.
- Access suppression is subject to Java module restrictions.

### Invoking methods with parameters

When retrieving a method, Reflection requires the exact parameter types and their order.

The method lookup uses parameter types, not parameter values.

---

## 7. Reflection on Constructors

A constructor is a special class member used to initialize objects.

Using the `Constructor` class, we can inspect constructors and create objects dynamically.

### Important Constructor APIs

| Method                                   | Purpose                                                         |
|------------------------------------------|-----------------------------------------------------------------|
| `getConstructors()`                      | Returns public constructors declared by the class.              |
| `getDeclaredConstructors()`              | Returns all constructors declared directly in the class.        |
| `getConstructor(parameterTypes)`         | Retrieves a specific public constructor.                        |
| `getDeclaredConstructor(parameterTypes)` | Retrieves a specific constructor regardless of access modifier. |
| `getName()`                              | Returns the constructor's declaring class name.                 |
| `getParameterTypes()`                    | Returns constructor parameter types.                            |
| `getParameterCount()`                    | Returns the number of constructor parameters.                   |
| `getModifiers()`                         | Returns constructor modifiers.                                  |
| `newInstance(args)`                      | Invokes the constructor and creates a new object.               |
| `setAccessible(true)`                    | Attempts to suppress Java language access checks.               |

### Difference between `getConstructors()` and `getDeclaredConstructors()`

| Feature                     | `getConstructors()` | `getDeclaredConstructors()` |
|-----------------------------|---------------------|-----------------------------|
| Public constructors         | Yes                 | Yes                         |
| Private constructors        | No                  | Yes                         |
| Protected constructors      | No                  | Yes                         |
| Default-access constructors | No                  | Yes                         |
| Inherited constructors      | No                  | No                          |

### Understanding `Constructor.newInstance()`

- Used to create objects dynamically through Reflection.
- Invokes the selected constructor.
- Constructor arguments must match the declared parameter types.
- Private constructors can sometimes be invoked after suppressing access checks.
- Module restrictions can prevent reflective access.
- Constructor invocation can throw `InvocationTargetException` if the constructor itself throws an exception.

### Important distinction

A constructor is not an ordinary method.

- A constructor initializes a new object.
- A method performs an operation on an existing object or performs a static operation.
- `Constructor.newInstance()` creates a new object.
- `Method.invoke()` executes an existing method.

---

## 8. Understanding Access Modifiers in Reflection

Java provides four commonly used access levels.

| Modifier                  | Same Class | Same Package | Subclass in Other Package              | Other Package |
|---------------------------|------------|--------------|----------------------------------------|---------------|
| `public`                  | Yes        | Yes          | Yes                                    | Yes           |
| `protected`               | Yes        | Yes          | Yes, subject to protected access rules | No            |
| Default (package-private) | Yes        | Yes          | No                                     | No            |
| `private`                 | Yes        | No           | No                                     | No            |

Reflection does not automatically bypass these access restrictions.

### `setAccessible(true)`

- Requests suppression of normal Java language access checks.
- Useful when accessing private members.
- Does not change the actual access modifier of the member.
- Does not make a private field or method public.
- Is subject to Java module access restrictions.

---

## 9. Breaking Singleton Using Reflection

### What is Singleton?

Singleton is a creational design pattern that ensures a class has only one instance and provides a global access point to that instance.

### How does Reflection break Singleton?

A conventional Singleton generally uses:

- A private constructor.
- A static instance variable.
- A public static method to return the instance.

Normally, external classes cannot directly invoke the private constructor.

However, Reflection can:

1. Retrieve the private constructor.
2. Attempt to suppress access checks.
3. Invoke the constructor using `newInstance()`.
4. Create another object independently of the existing Singleton instance.

Therefore, the conventional Singleton implementation can be broken through Reflection.

### Important point

A private constructor alone does not guarantee protection against reflective object creation.

---

## 10. Preventing Reflection from Breaking Singleton

There are different approaches to protect Singleton implementations.

### 10.1 Constructor Guard

A constructor guard maintains a flag to track whether the Singleton instance has already been initialized.

Its working principle:

1. During the first object creation, the flag indicates that no instance has been created.
2. The constructor allows object creation.
3. The flag is updated to indicate initialization.
4. If Reflection invokes the constructor again, the guard detects the repeated invocation.
5. The constructor throws an exception to reject the second object creation.

**Limitation:**

A simple boolean guard is not a fully robust protection mechanism against every concurrency or low-level attack. It must be designed carefully, especially when considering initialization and thread safety.

### 10.2 Enum Singleton

Enum Singleton is generally the recommended standard Java approach when a Singleton must be protected against reflective constructor invocation.

Advantages:

- Java ensures that an enum constant is created only once per enum class loader.
- Enum constructors cannot be invoked reflectively to create additional enum instances.
- Serialization and deserialization are handled safely by Java's enum mechanism.
- It provides a simple and robust Singleton implementation.

### Comparison

| Approach                 | Reflection Protection                             | Recommendation        |
|--------------------------|---------------------------------------------------|-----------------------|
| Private constructor only | Can be bypassed                                   | Basic Singleton       |
| Constructor guard        | Prevents ordinary repeated constructor invocation | Additional protection |
| Enum Singleton           | Java prevents reflective enum instantiation       | Recommended           |

---

## 11. Important Reflection Limitations

Although Reflection is powerful, it has some disadvantages.

### Performance

- Reflective operations can have additional overhead compared with direct method or field access.
- Modern JVM optimizations can reduce some of this overhead.
- Performance should be measured for critical operations.

### Security

- Reflection can expose internal implementation details.
- It can access non-public members when access checks can be suppressed.
- Unrestricted reflective access can weaken encapsulation.

### Maintainability

- Refactoring class names, field names, or method signatures can break reflection-based code.
- Many errors are discovered at runtime rather than compile time.
- Reflection-based code can be harder to understand and debug.

### Module Restrictions

- Java 9 introduced the module system.
- Strong encapsulation can restrict reflective access to members in other modules.
- `setAccessible(true)` is not guaranteed to work in every situation.

### Type Safety

- Reflection often works with runtime metadata and `Object` values.
- Incorrect types or arguments can cause runtime exceptions.
- Compile-time type checking is reduced.

---

**Final takeaway:** Reflection allows Java programs to inspect and interact with classes, fields, methods, and constructors at runtime. It is an important mechanism behind many Java frameworks, but it should be used carefully because it can reduce encapsulation, type safety, and maintainability.
