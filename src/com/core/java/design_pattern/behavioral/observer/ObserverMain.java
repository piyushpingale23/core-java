package com.core.java.design_pattern.behavioral.observer;

public class ObserverMain {

    public static void main(String[] args) {

        // Create Observable
        Observable youtubeChannel = new Observable();

        // Create Observers
        Observer subscriberOne = new SubscriberOne();
        Observer subscriberTwo = new SubscriberTwo();

        // Register observers
        youtubeChannel.add(subscriberOne);
        youtubeChannel.add(subscriberTwo);

        // Notify all subscribers
        youtubeChannel.notify("New Java video uploaded!");

        System.out.println("------------------------");

        // Remove subscriber two
        youtubeChannel.remove(subscriberTwo);

        // Notify again
        youtubeChannel.notify("New Spring Boot video uploaded!");
    }
}
