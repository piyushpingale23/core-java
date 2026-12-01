package com.core.java.design_pattern.behavioral.observer;

public class SubscriberOne implements Observer {

    @Override
    public void update(String message) {

        System.out.println("Subscriber One received: " + message);
    }
}
