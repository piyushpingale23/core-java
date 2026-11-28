package com.core.java.reflection.singleton.preventsingleton;

import java.lang.reflect.Constructor;

public class PreventSingleton {

    public static void main(String[] args) throws Exception {

        // Get the Singleton instance normally
        Singleton s1 = Singleton.getInstance();

        try {

            // Obtain the private constructor using Reflection
            Constructor<Singleton> constructor = Singleton.class.getDeclaredConstructor();

            // Bypass the private access restriction
            constructor.setAccessible(true);

            // Attempt to create another instance using Reflection
            Singleton s2 = constructor.newInstance();

            System.out.println("Singleton instance: " + s1);
            System.out.println("Reflection instance: " + s2);

            System.out.println("Same object: " + (s1 == s2));

        } catch (Exception e) {

            System.out.println("\nReflection failed to create another instance");

            System.out.println("Exception: " + e.getCause());
        }
    }
}