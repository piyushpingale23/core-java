package com.core.java.array.logical.intermediate;

import java.util.Arrays;

public class RearrangePositiveNegativeAlternately {

    public static void main(String[] args) {

        int[] array = {1, 2, -3, -4, 5, -6};
        int[] newArray = new int[array.length];

        System.out.println("Before Rearrangement: " + Arrays.toString(array));

        int positive = 0;
        int negative = 1;

        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 0) {
                newArray[positive] = array[i];
                positive += 2;
            } else {
                newArray[negative] = array[i];
                negative += 2;
            }
        }

        System.out.println("After Rearrangement: " + Arrays.toString(newArray));
    }
}