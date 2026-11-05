package com.core.java.array.logical.basic;

public class AverageOfArrayElements {

    public static void main(String[] args) {

        int[] array = {4, 1, 3, 6, 2};

        int sum = 0;

        for(int i = 0; i < array.length; i ++) {
            sum += array[i];
        }

        System.out.println("Average of array elements: " + (sum / array.length ));
    }
}
