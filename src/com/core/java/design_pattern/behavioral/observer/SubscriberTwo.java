package com.core.java.design_pattern.behavioral.observer;

public class SubscriberTwo implements Observer {

    @Override
    public void update(String message) {

        System.out.println("Subscriber Two received: " + message);
    }
}