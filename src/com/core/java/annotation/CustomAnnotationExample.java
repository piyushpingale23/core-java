package com.core.java.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Custom Annotation
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface IsValidAge {
    int value();
}

// Using the custom annotation
@IsValidAge(25)
class Person {
}

// Main class
public class CustomAnnotationExample {

    public static void main(String[] args) {

        Class<Person> clazz = Person.class;

        IsValidAge annotation = clazz.getAnnotation(IsValidAge.class);

        System.out.println("Age: " + annotation.value());
    }
}
