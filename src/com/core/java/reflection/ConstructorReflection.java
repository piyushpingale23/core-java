package com.core.java.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

public class ConstructorReflection {

    public static void main(String[] args) throws Exception {

        Class<?> clazz = User.class;

        // 1. Get all declared constructors
        System.out.println("----- All Declared Constructors -----");

        Constructor<?>[] constructors = clazz.getDeclaredConstructors();

        for (Constructor<?> constructor : constructors) {
            System.out.println(constructor);
        }

        // 2. Get the default constructor
        System.out.println("\n----- Default Constructor -----");

        Constructor<?> defaultConstructor = clazz.getDeclaredConstructor();

        System.out.println("Constructor Name: " + defaultConstructor.getName());
        System.out.println("Parameter Count: " + defaultConstructor.getParameterCount());
        System.out.println("Modifiers: " + Modifier.toString(defaultConstructor.getModifiers()));

        // 3. Invoke the default constructor
        User user1 = (User) defaultConstructor.newInstance();

        System.out.println("\nUser object created using default constructor:");
        user1.display();

        // 4. Get parameterized constructor
        System.out.println("\n----- Parameterized Constructor -----");

        Constructor<?> parameterizedConstructor = clazz.getDeclaredConstructor(int.class, String.class, String.class);

        System.out.println("Constructor Name: " + parameterizedConstructor.getName());
        System.out.println("Parameter Count: " + parameterizedConstructor.getParameterCount());

        // 5. Invoke parameterized constructor
        User user2 = (User) parameterizedConstructor.newInstance(101, "Piyush", "piyush@gmail.com");

        System.out.println("\nUser object created using parameterized constructor:");
        user2.display();

        // 6. Invoke private constructor (if the User class had one)
        // User currently has public constructors, so this section
        // demonstrates how to access a constructor reflectively.
        // If a private constructor exists, setAccessible(true) may be required.

        // 7. Get constructor parameter types
        System.out.println("\n----- Constructor Parameter Types -----");

        Class<?>[] parameterTypes = parameterizedConstructor.getParameterTypes();

        for (Class<?> parameterType : parameterTypes) {
            System.out.println(parameterType.getName());
        }
    }
}