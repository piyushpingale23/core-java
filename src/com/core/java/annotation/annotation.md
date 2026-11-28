
# Java Annotations

## 1. What are Annotations?

- Annotations are metadata attached to Java code.
- Metadata means information about the code rather than the actual business logic.
- Annotations provide additional information to the compiler, JVM, frameworks or other tools.
- Annotations themselves generally do not execute business logic.
- Frameworks such as Spring, Hibernate and JUnit use annotations to identify and process specific classes, methods and fields.

## 2. How Annotations Work Internally

1. **Source Code:** Annotations are declared and applied to Java classes, methods, fields, etc.
2. **Compilation:** The Java compiler processes annotations and performs applicable validations.
3. **Class File:** Annotation metadata may be stored in the compiled `.class` file, depending on its retention policy.
4. **JVM:** The JVM loads the compiled class and its metadata.
5. **Reflection:** Runtime-retained annotations can be accessed through Java Reflection APIs.
6. **Processing:** Application code or frameworks inspect annotation metadata and perform the required operations.

**Important:** An annotation does not automatically execute business logic. The compiler, annotation processor or framework must interpret and process it.

## 3. Relationship Between Annotations and Reflection

- Annotations and Reflection are closely related.
- Reflection allows us to inspect annotation metadata at runtime.
- Runtime annotations can be retrieved using methods such as:
    - `getAnnotation()`
    - `getAnnotations()`
    - `getDeclaredAnnotations()`
    - `isAnnotationPresent()`
- Reflection can inspect annotations on classes, methods, fields, constructors and parameters.
- Annotations do not always require Reflection. They can also be processed at compile time using the Annotation Processing API or other tools.

## 4. Types of Predefined Annotations

Java predefined annotations can be broadly divided into two categories.

### A. Meta-Annotations

- Meta-annotations are annotations used on other annotation types.
- They define the behavior, restrictions and characteristics of custom annotations.

Important meta-annotations:

| Annotation    | Purpose                                                                    |
|---------------|----------------------------------------------------------------------------|
| `@Target`     | Defines where an annotation can be applied.                                |
| `@Retention`  | Defines how long annotation metadata is retained.                          |
| `@Documented` | Indicates that an annotation should appear in generated Javadoc.           |
| `@Inherited`  | Allows class-level annotations to be inherited by subclasses.              |
| `@Repeatable` | Allows an annotation to be applied multiple times to the same declaration. |

### B. Annotations Used on Java Code

These annotations are directly applied to Java classes, methods, interfaces, etc.

| Annotation             | Purpose                                                                                                     |
|------------------------|-------------------------------------------------------------------------------------------------------------|
| `@Override`            | Indicates that a method overrides an inherited method.                                                      |
| `@Deprecated`          | Indicates that a class, method or field is deprecated.                                                      |
| `@SuppressWarnings`    | Suppresses specified compiler warnings.                                                                     |
| `@FunctionalInterface` | Indicates that an interface is intended to have exactly one abstract method.                                |
| `@SafeVarargs`         | Indicates that a varargs method or constructor performs safe operations with its generic varargs parameter. |
| `@Native`              | Marks a field whose value is referenced from native code.                                                   |

## 5. @Target Annotation

- `@Target` defines the locations where a custom annotation can be applied.
- It restricts the usage of an annotation to specific Java elements.
- If an annotation is applied to an unsupported location, the compiler reports an error.

Important `ElementType` values:

| ElementType        | Allowed Target                                  |
|--------------------|-------------------------------------------------|
| `TYPE`             | Classes, interfaces, enums and annotation types |
| `FIELD`            | Fields                                          |
| `METHOD`           | Methods                                         |
| `CONSTRUCTOR`      | Constructors                                    |
| `PARAMETER`        | Method or constructor parameters                |
| `LOCAL_VARIABLE`   | Local variables                                 |
| `ANNOTATION_TYPE`  | Annotation types                                |
| `PACKAGE`          | Packages                                        |
| `TYPE_PARAMETER`   | Type parameters                                 |
| `TYPE_USE`         | Type usages                                     |
| `MODULE`           | Modules                                         |
| `RECORD_COMPONENT` | Record components                               |

## 6. @Retention Annotation

- `@Retention` defines how long annotation metadata is retained.
- Java provides three retention policies.

| Retention Policy | Description                                                                                |
|------------------|--------------------------------------------------------------------------------------------|
| `SOURCE`         | Available only in source code and discarded from the compiled class representation.        |
| `CLASS`          | Stored in the `.class` file but not guaranteed to be available through runtime Reflection. |
| `RUNTIME`        | Stored and available through runtime Reflection.                                           |

**Important Points:**

- `CLASS` is the default retention policy when `@Retention` is not specified.
- `RUNTIME` is commonly used for custom annotations that need to be processed at runtime.
- `SOURCE` is useful for compile-time tools and compiler-related processing.

## 7. Other Meta-Annotations

### @Documented
- Indicates that an annotation should be included in generated Javadoc documentation.
- It does not affect runtime behavior or Reflection.

### @Inherited
- Allows an annotation applied to a class to be inherited by its subclasses.
- It applies only to class-level annotations through superclass inheritance.
- It does not apply to interfaces, methods, fields or constructors.

### @Repeatable
- Allows the same annotation to be applied multiple times to the same declaration.
- Uses a container annotation to represent repeated annotations.
- Reflection provides `getAnnotationsByType()` to retrieve repeated annotations.

## 8. Custom Annotations

- Custom annotations are user-defined annotations.
- They allow developers to attach their own metadata to Java code.
- Java uses the `@interface` keyword to declare an annotation type.
- Annotation elements define the metadata values that can be supplied when using an annotation.
- Annotation elements can have default values.
- Custom annotations can be applied to classes, methods, fields, constructors and other supported locations depending on their `@Target`.

### Allowed Annotation Element Types

Annotation elements support only specific types:

- Primitive types.
- String.
- Class.
- Enum.
- Annotation types.
- Arrays of the above types.

Collections and arbitrary user-defined objects are not allowed as annotation element types.

## 9. Custom Annotation Processing Using Reflection

- Declaring a custom annotation only defines metadata.
- Applying an annotation attaches metadata to a Java element.
- Runtime retention makes the annotation accessible through Reflection.
- Reflection retrieves the annotation metadata.
- The application reads annotation values and implements the required business logic.
- The actual behavior depends on the processing logic written by the developer.

## 10. Important Points to Remember

1. Annotations represent metadata, not business logic.
2. `@interface` is used to declare custom annotation types.
3. `@Target` defines where an annotation can be applied.
4. `@Retention` defines how long annotation metadata is retained.
5. `SOURCE`, `CLASS` and `RUNTIME` are the three retention policies.
6. `CLASS` is the default retention policy.
7. Runtime annotations can be accessed using Reflection.
8. Reflection is one way to process annotations, but it is not the only way.
9. Frameworks such as Spring use annotation metadata to configure and manage application behavior.
10. Custom annotations require separate processing logic to perform any actual operation.
