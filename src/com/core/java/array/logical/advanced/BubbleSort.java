package com.core.java.array.logical.advanced;

import java.util.Arrays;

public class BubbleSort {

    public static void main(String[] args) {

        int[] array = {1, 3, 2, 6, 4, 1, 4, 3, 2, 7};

        System.out.println("Before sort: " + Arrays.toString(array));

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] =  array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        System.out.println("After sort: " + Arrays.toString(array));

    }
}
