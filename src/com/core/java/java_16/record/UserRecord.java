package com.core.java.java_16.record;

public record UserRecord(String name, int age) {

    // Static field
    private static int userCount = 0;

    // Canonical constructor
    public UserRecord(String name, int age) {

        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }

        this.name = name;
        this.age = age;

        userCount++;
    }

    // Additional constructor
    public UserRecord(String name) {
        this(name, 18);
    }

    // Static method
    public static int getUserCount() {
        return userCount;
    }

    // Instance method
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class RecordMain {

    public static void main(String[] args) {

        // Calling canonical constructor
        UserRecord user1 = new UserRecord("Piyush", 25);

        // Calling additional constructor
        UserRecord user2 = new UserRecord("Rahul");

        // Calling instance method
        user1.display();
        user2.display();

        // Accessing Record components
        System.out.println("Name: " + user1.name());
        System.out.println("Age: " + user1.age());

        // Calling static method
        System.out.println("Total users: " + UserRecord.getUserCount());
    }
}

