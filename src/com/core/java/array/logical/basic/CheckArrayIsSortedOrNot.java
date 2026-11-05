package com.core.java.array.logical.basic;

public class CheckArrayIsSortedOrNot {

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5};

        boolean isSorted = true;
//        for (int i = 0; i < array.length - 1; i++) {
//
//            if (array[i] > array[i + 1]) {
//                isSorted = false;
//                break;
//            }
//        }

        int i = 0;
        int j = i + 1;
        while (i < array.length - 1) {
            if (array[i] > array[j]) {
                isSorted = false;
                break;
            }
            i ++;
            j ++;
        }

        if (isSorted) {
            System.out.println("Array is sorted");
        } else System.out.println("Array is not sorted");
    }
}
