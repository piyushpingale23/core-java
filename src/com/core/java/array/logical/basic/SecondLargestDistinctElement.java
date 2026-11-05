package com.core.java.array.logical.basic;

public class SecondLargestDistinctElement {

    public static void main(String[] args) {

        int[] array = {10, 20, 5, 20, 15};

        int firstLargest = 0;
        int secondLargest = 0;

        for (int i = 0; i < array.length; i++) {

            if (array[i] > firstLargest) {
                secondLargest = firstLargest;
                firstLargest = array[i];
            }

        }

        System.out.println("First largest element in array : " + firstLargest);
        System.out.println("Second largest element in array: " + secondLargest);
    }
}
