package com.core.java.array.logical.basic;

// Count positive, negative and zero elements
public class CountNumbers {

    public static void main(String[] args) {

        int[] array = {1, -2, 0, 4, -5, 0, 6};

        int positive = 0;
        int negative = 0;
        int zero = 0;

        // Approach 1: Brute Force Technique
//        for (int i = 0; i < array.length; i++) {
//            if (array[i] > 0) {
//                positive ++;
//            } else if (array[i] < 0) {
//                negative ++;
//            } else zero ++;
//        }


        // Approach 2: Two Pointers
        int start = 0;
        int end = array.length - 1;
        while (start <= end) {

            // Process left element
            if (array[start] > 0) {
                positive++;
            } else if (array[start] < 0) {
                negative++;
            } else {
                zero++;
            }

            // Process right element only if it is different
            if (start != end) {

                if (array[end] > 0) {
                    positive++;
                } else if (array[end] < 0) {
                    negative++;
                } else {
                    zero++;
                }
            }
            start++;
            end--;
        }

        System.out.println("Zero count    : " + zero);
        System.out.println("Positive count: " + positive);
        System.out.println("Negative count: " + negative);
    }

}
