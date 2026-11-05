package com.core.java.array.logical.basic;

import java.util.Arrays;

public class SwapFirstAndLastElement {

    public static void main(String[] args) {

        int[] array = {10, 20, 30, 40, 50};

        System.out.println("Original array: " + Arrays.toString(array));

        int first = 0;
        int last = array.length - 1;

        int temp = array[first];
        array[first] = array[last];
        array[last] = temp;

        System.out.println("After swapping first & last element: " + Arrays.toString(array));
    }
}
