package com.core.java.reflection;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class FieldReflection {

    public static void main(String[] args) throws Exception {

        User user = new User(101, "Piyush", "piyush@example.com");

        Class<?> clazz = user.getClass();

        // 1. getFields() - public fields only
        System.out.println("========== All getFields() ==========");

        Field[] publicFields = clazz.getFields();

        for (Field field : publicFields) {
            System.out.println(field.getName());
        }

        // 2. getDeclaredFields() - all fields declared in class
        System.out.println("\n========== All getDeclaredFields() ==========");

        Field[] declaredFields = clazz.getDeclaredFields();

        for (Field field : declaredFields) {
            System.out.println(field.getName());
        }

        // 3. getDeclaredField() - retrieve specific field
        System.out.println("\n========== Specific getDeclaredField() ==========");

        Field nameField = clazz.getDeclaredField("name");

        System.out.println("Field Name: " + nameField.getName());
        System.out.println("Field Type: " + nameField.getType());
        System.out.println("Field Modifiers: " + Modifier.toString(nameField.getModifiers()));

        // 4. Read private field
        nameField.setAccessible(true);

        System.out.println("\n========== READ FIELD ==========");

        System.out.println("Name: " + nameField.get(user));

        // 5. Modify private field
        System.out.println("\n========== MODIFY FIELD ==========");

        nameField.set(user, "Rahul");

        System.out.println("Updated Name: " + nameField.get(user));

        // 6. Read another private field
        Field idField = clazz.getDeclaredField("id");

        idField.setAccessible(true);

        System.out.println("\nID: " + idField.get(user));

        // 7. Modify ID
        idField.set(user, 999);

        System.out.println("Updated ID: " + idField.get(user));

        // 8. Static field
        System.out.println("\n========== STATIC FIELD ==========");

        Field staticField = clazz.getDeclaredField("applicationName");

        System.out.println("Is Static: " + Modifier.isStatic(staticField.getModifiers()));

        // Static fields don't require an instance
        System.out.println("Before: " + staticField.get(null));

        staticField.set(null, "UpdatedReflectionDemo");

        System.out.println("After: " + staticField.get(null));

        // 9. Display modified object
        System.out.println("\n========== FINAL OBJECT ==========");

        user.display();
    }
}
