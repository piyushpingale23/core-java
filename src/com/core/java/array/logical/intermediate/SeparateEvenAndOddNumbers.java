package com.core.java.array.logical.intermediate;

import java.util.Arrays;

public class SeparateEvenAndOddNumbers {

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5, 6};
        int[] newArray = new int[array.length];

        System.out.println("Before SeparateEvenAndOddNumbers: " + Arrays.toString(array));

        // Approach 1: Brute Force (Order Maintained)
//        int index = 0;
//        for (int i = 0; i < array.length; i++) {
//            if (array[i] % 2 == 0) {
//                newArray[index] = array[i];
//                index ++;
//            }
//        }
//        for (int i = 0; i < array.length; i++) {
//            if (array[i] % 2 != 0) {
//                newArray[index] = array[i];
//                index ++;
//            }
//        }
//        System.out.println("Before SeparateEvenAndOddNumbers: " + Arrays.toString(newArray));

        // Approach 2: Order is not maintained
//        int odd = 0;
//        int even = array.length - 1;
//        for (int i = 0; i < array.length; i ++) {
//            if (array[i] % 2 != 0) {
//                newArray[odd] = array[i];
//                odd ++;
//            } else {
//                newArray[even] = array[i];
//                even --;
//            }
//        }
//        System.out.println("Before SeparateEvenAndOddNumbers: " + Arrays.toString(newArray));


        // Approach 3: Using Bubble Sort Technique (Order is not maintained)
        int start = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                int temp = array[i];
                array[i] = array[start];
                array[start] = temp;
                start ++;
            }
        }
        // 2 1 3 4 5 6 (i = 0 and start = 1)
        // 2 1 3 4 5 6 (i = 1 and start = 1)
        // 2 1 3 4 5 6 (i = 2 and start = 1)
        // 2 4 3 1 5 6 (i = 3 and start = 2)
        // 2 4 3 1 5 6 (i = 4 and start = 2)
        // 2 4 6 1 5 3 (i = 5 and start = 3)
        System.out.println("After SeparateEvenAndOddNumbers : " + Arrays.toString(array));


    }
}
