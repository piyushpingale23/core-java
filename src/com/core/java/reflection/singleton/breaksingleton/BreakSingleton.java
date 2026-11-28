package com.core.java.reflection.singleton.breaksingleton;

import java.lang.reflect.Constructor;

public class BreakSingleton {

    public static void main(String[] args) throws Exception {

        // Get the Singleton instance normally
        Singleton s1 = Singleton.getInstance();

        // Obtain the private constructor using Reflection
        Constructor<Singleton> constructor = Singleton.class.getDeclaredConstructor();

        // Bypass the private access restriction
        constructor.setAccessible(true);

        // Create another instance using Reflection
        Singleton s2 = constructor.newInstance();

        System.out.println("Singleton instance: " + s1);
        System.out.println("Reflection instance: " + s2);

        System.out.println("Same object: " + (s1 == s2));
    }
}