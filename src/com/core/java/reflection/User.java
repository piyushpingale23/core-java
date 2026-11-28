
package com.core.java.reflection;

public class User {

    private int id;
    private String name;
    private String email;

    public static String applicationName = "ReflectionDemo";

    public User() {
    }

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public void display() {
        System.out.println("User: " + id + ", " + name + ", " + email);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private void calculate() {
        System.out.println("Private calculate method executed");
    }

    public static void applicationInfo() {
        System.out.println("Application: " + applicationName);
    }

    public String greet(String message) {
        return message + " " + name;
    }
}
