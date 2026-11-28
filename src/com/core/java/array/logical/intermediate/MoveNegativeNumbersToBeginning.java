package com.core.java.array.logical.intermediate;

import java.util.Arrays;

public class MoveNegativeNumbersToBeginning {

    public static void main(String[] args) {

        int[] array = {1, -2, 3, -4, 0, -5, 6};

        System.out.println("Before MoveNegativeNumbersToBeginning: " + Arrays.toString(array));

        int[] newArray = new int[array.length];

        // Approach 1:
//        int negativeCount = 0;
//        for (int i = 0; i < array.length; i++) {
//            if (array[i] < 0) {
//                negativeCount ++;
//            }
//        }
//
//        int negativeIndex = 0;
//        int nonNegativeIndex = array.length - 1 - negativeCount;
//        for (int i = 0; i < array.length; i ++) {
//            if (array[i] < 0) {
//                newArray[negativeIndex] = array[i];
//                negativeIndex ++;
//            } else {
//                newArray[nonNegativeIndex] = array[i];
//                nonNegativeIndex ++;
//            }
//        }

        // Approach 2:
//        int negativeIndex = 0;
//        int nonNegativeIndex = array.length - 1;
//        for (int i = 0; i < array.length; i++) {
//            if (array[i] < 0) {
//                newArray[negativeIndex] = array[i];
//                negativeIndex ++;
//            } else {
//                newArray[nonNegativeIndex] = array[i];
//                nonNegativeIndex --;
//            }
//        }

        // Approach 3:
//        int index = 0;
//        for (int i = 0; i < array.length; i++) {
//            if (array[i] < 0) {
//                newArray[index] = array[i];
//                index ++;
//            }
//        }
//        for (int i = 0; i < array.length; i++) {
//            if (array[i] >= 0) {
//                newArray[index] = array[i];
//                index ++;
//            }
//        }
//        System.out.println("After MoveNegativeNumbersToBeginning : " + Arrays.toString(newArray));

        // Approach 4: Using Bubble Sort Logic
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j + 1] < 0) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        System.out.println("After MoveNegativeNumbersToBeginning : " + Arrays.toString(array));










































    }
}
