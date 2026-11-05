package com.core.java.array.logical.basic;

import java.util.Arrays;

public class MoveZerosToEnd {

    public static void main(String[] args) {

        int[] array = {0, 1, 0, 3, 12, 0, 5};

        System.out.println("Original array: " + Arrays.toString(array));

        for (int i = 0; i < array.length; i++) {

            for (int j = i; j < array.length - 1; j++) {

                if (array[j] == 0) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }

            }

        }

        System.out.println("Array after moving zeros: " + Arrays.toString(array));
    }
}
