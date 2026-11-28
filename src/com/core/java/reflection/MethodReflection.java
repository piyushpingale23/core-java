package com.core.java.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class MethodReflection {

    public static void main(String[] args) throws Exception {

        User user = new User(101, "Piyush", "piyush@example.com");

        Class<?> clazz = user.getClass();

        // 1. getMethods() - public methods including inherited methods
        System.out.println("========== getMethods() ==========");

        Method[] publicMethods = clazz.getMethods();

        for (Method method : publicMethods) {
            System.out.println(method.getName());
        }

        // 2. getDeclaredMethods() - methods declared in class
        System.out.println("\n========== getDeclaredMethods() ==========");

        Method[] declaredMethods = clazz.getDeclaredMethods();

        for (Method method : declaredMethods) {
            System.out.println(method.getName());
        }

        // 3. Retrieve specific method
        System.out.println("\n========== getDeclaredMethod() ==========");

        Method displayMethod = clazz.getDeclaredMethod("display");

        System.out.println("Method Name: " + displayMethod.getName());
        System.out.println("Return Type: " + displayMethod.getReturnType());
        System.out.println("Parameters: " + displayMethod.getParameterCount());
        System.out.println("Modifiers: " + Modifier.toString(displayMethod.getModifiers()));

        // 4. Invoke display() method
        System.out.println("\n========== INVOKE METHOD - 1 ==========");

        displayMethod.invoke(user);

        System.out.println("\n========== INVOKE METHOD - 2 ==========");

        Constructor<?> userClassConstructor = clazz.getConstructor(int.class, String.class, String.class);
        User newUser = (User) userClassConstructor.newInstance(2, "shruti", "shruti@gmail.com");
        newUser.display();

        // 5. Invoke method with parameters
        System.out.println("\n========== METHOD WITH PARAMETERS ==========");

        Method greetMethod = clazz.getDeclaredMethod("greet", String.class);

        Object result = greetMethod.invoke(user, "Hello");

        System.out.println("Return Value: " + result);

        // 6. Invoke private method
        System.out.println("\n========== PRIVATE METHOD ==========");

        Method calculateMethod = clazz.getDeclaredMethod("calculate");

        calculateMethod.setAccessible(true);

        calculateMethod.invoke(user);

        // 7. Invoke static method
        System.out.println("\n========== STATIC METHOD ==========");

        Method applicationInfoMethod = clazz.getDeclaredMethod("applicationInfo");

        applicationInfoMethod.invoke(null);

        // 8. Invoke setter
        System.out.println("\n========== INVOKE SETTER ==========");

        Method setNameMethod = clazz.getDeclaredMethod("setName", String.class);

        setNameMethod.invoke(user, "Rahul");

        user.display();
    }
}
