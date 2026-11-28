package com.core.java.reflection.singleton.breaksingleton;

public class Singleton {

    private static final Singleton INSTANCE = new Singleton();

    private Singleton() {
        System.out.println("Singleton constructor called");
    }

    public static Singleton getInstance() {
        return INSTANCE;
    }
}