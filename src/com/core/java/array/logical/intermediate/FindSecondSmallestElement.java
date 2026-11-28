package com.core.java.array.logical.intermediate;

import java.util.Arrays;

public class FindSecondSmallestElement {

    public static void main(String[] args) {

        int[] array = {4, 1, 2, 1, 3};

        System.out.println("Original array: " + Arrays.toString(array));

        int firstSmall = Integer.MAX_VALUE;
        int secondSmall = Integer.MAX_VALUE;

        for (int i = 0; i < array.length; i++) {
            if (array[i] < firstSmall) {
                secondSmall = firstSmall;
                firstSmall = array[i];
            } else if (array[i] > firstSmall && array[i] < secondSmall) {
                secondSmall = array[i];
            }
        }

        System.out.println("First Smallest element in array: " + firstSmall);
        System.out.println("Second Smallest element in array: " + secondSmall);
    }
}
