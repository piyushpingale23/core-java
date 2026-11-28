package com.core.java.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class ClassReflection {

    public static void main(String[] args) throws Exception {

        User user = new User(101, "Piyush", "piyush@example.com");

        // 1. Obtaining Class object using Class.forName()
        Class<?> clazz1 = Class.forName("com.core.java.reflection.User");

        // 2. Obtaining Class object using .class
        Class<?> clazz2 = User.class;

        // 3. Obtaining Class object using getClass()
        Class<?> clazz3 = user.getClass();

        System.out.println("========== CLASS OBJECT ==========");

        System.out.println(clazz1);
        System.out.println(clazz2);
        System.out.println(clazz3);

        System.out.println("Same Class object: " + (clazz1 == clazz2));
        System.out.println("Same Class object: " + (clazz2 == clazz3));

        // Class name
        System.out.println("\n========== CLASS INFORMATION ==========");

        System.out.println("Name: " + clazz1.getName());
        System.out.println("Simple Name: " + clazz1.getSimpleName());
        System.out.println("Package: " + clazz1.getPackageName());

        // Superclass
        System.out.println("Superclass: " + clazz1.getSimpleName());

        // Interfaces
        Class<?>[] interfaces = clazz1.getInterfaces();

        for (Class<?> interfaceClass : interfaces) {
            System.out.println("Interface: " + interfaceClass.getName());
        }

        // Class modifiers
        int modifiers = clazz1.getModifiers();

        System.out.println("Is Public: " + Modifier.isPublic(modifiers));
        System.out.println("Is Abstract: " + Modifier.isAbstract(modifiers));
        System.out.println("Is Final: " + Modifier.isFinal(modifiers));

        // Declared fields
        System.out.println("\n========== DECLARED FIELDS ==========");

        Field[] fields = clazz1.getDeclaredFields();

        for (Field field : fields) {
            System.out.println(field);
        }

        // Declared methods
        System.out.println("\n========== DECLARED METHODS ==========");

        Method[] methods = clazz1.getDeclaredMethods();

        for (Method method : methods) {
            System.out.println(method);
        }

        // Declared constructors
        System.out.println("\n========== DECLARED CONSTRUCTORS ==========");

        Constructor<?>[] constructors = clazz1.getDeclaredConstructors();

        for (Constructor<?> constructor : constructors) {
            System.out.println(constructor);
        }
    }
}
