package com.core.java.java_17.sealed;

sealed class Vehicle permits Car, Bike, Truck {

    void start() {
        System.out.println("Starting vehicle");
    }
}

// Inheritance stops here
final class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Starting car");
    }
}

// Inheritance remains restricted
sealed class Bike extends Vehicle permits SportsBike {

    @Override
    void start() {
        System.out.println("Starting bike");
    }
}

final class SportsBike extends Bike {

    @Override
    void start() {
        System.out.println("Starting sports bike");
    }
}

// Inheritance is reopened
non-sealed class Truck extends Vehicle {

    @Override
    void start() {
        System.out.println("Starting truck");
    }
}

// Allowed because Truck is non-sealed
class ElectricTruck extends Truck {

    @Override
    void start() {
        System.out.println("Starting electric truck");
    }
}

public class SealedClassMain {

    public static void main(String[] args) {

        Vehicle v1 = new Car();
        Vehicle v2 = new SportsBike();
        Vehicle v3 = new ElectricTruck();

        v1.start();
        v2.start();
        v3.start();
    }
}
