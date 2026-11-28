package com.core.java.reflection.singleton.preventsingleton;

public class Singleton {

    private static final Singleton INSTANCE = new Singleton();

    private static boolean initialized = false;

    private Singleton() {

        if (initialized) {
            throw new IllegalStateException("Singleton instance already created");
        }

        initialized = true;

        System.out.println("Singleton constructor called");
    }

    public static Singleton getInstance() {
        return INSTANCE;
    }
}