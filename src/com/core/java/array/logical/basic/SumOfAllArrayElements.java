package com.core.java.array.logical.basic;

public class SumOfAllArrayElements {

    public static void main(String[] args) {

        int[] array = {10, 20, 30, 40, 50};

        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }

        System.out.println("Sum of all array elements: " + sum);
    }
}
