package com.core.java.multithreading.threadlocal;

public class ThreadLocalExample {

    // One ThreadLocal object shared by both threads.
    private static final ThreadLocal<Integer> threadLocal = new ThreadLocal<>();

    public static void main(String[] args) {

        // Thread-1
        Thread t1 = new Thread(() -> {

            threadLocal.set(100);

            System.out.println(Thread.currentThread().getName() + " : " + threadLocal.get());

            threadLocal.remove();

        }, "Thread-1");


        // Thread-2
        Thread t2 = new Thread(() -> {

            threadLocal.set(200);

            System.out.println(Thread.currentThread().getName() + " : " + threadLocal.get());

            threadLocal.remove();

        }, "Thread-2");


        t1.start();
        t2.start();
    }
}

