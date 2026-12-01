package com.core.java.design_pattern.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class Observable {

    private final List<Observer> observers = new ArrayList<>();

    // Add a new observer
    public void add(Observer observer) {
        observers.add(observer);
    }

    // Remove an existing observer
    public void remove(Observer observer) {
        observers.remove(observer);
    }

    // Notify all registered observers
    public void notify(String message) {

        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}
