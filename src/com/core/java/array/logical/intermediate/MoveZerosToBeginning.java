package com.core.java.array.logical.intermediate;

import java.util.Arrays;

public class MoveZerosToBeginning {

    public static void main(String[] args) {

        int[] array = {1, 0, 2, 0, 3, 4};

        System.out.println("Before MoveZerosToBeginning: " + Arrays.toString(array));

        // Approach 1: Using bubble sort technique to move zeros to the beginning
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j + 1] == 0) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        System.out.println("After MoveZerosToBeginning : " + Arrays.toString(array));
    }
}
