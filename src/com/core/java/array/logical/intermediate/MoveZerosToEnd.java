package com.core.java.array.logical.intermediate;

import java.util.Arrays;

public class MoveZerosToEnd {

    public static void main(String[] args) {

        int[] array = {0, 1, 0, 3, 12, 0, 5};

        System.out.println("Before MoveZerosToEnd: " + Arrays.toString(array));

        // Approach 1: Using bubble sort technique to move zeros to the end
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] == 0) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        System.out.println("After MoveZerosToEnd : " + Arrays.toString(array));
    }
}
