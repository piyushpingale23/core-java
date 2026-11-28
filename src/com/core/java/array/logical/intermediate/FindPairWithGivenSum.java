package com.core.java.array.logical.intermediate;

public class FindPairWithGivenSum {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int sum = 6;
        boolean isSumFound = findPairWithGivenSum(arr, sum);
        if(isSumFound) {
            System.out.println("Pair found with sum " + sum);
        } else {
            System.out.println("No pair found with sum " + sum);
        }
    }

    private static boolean findPairWithGivenSum(int[] arr, int sum) {

        // Approach 1: Using while loop with consecutive elements
//        int i = 0;
//        while (i < arr.length - 1) {
//            int actualSum = arr[i] + arr[i + 1];
//            if (actualSum == sum) {
//                System.out.println("Pair found: " + arr[i] + ", " + arr[i + 1]);
//                return true;
//            }
//            i++;
//        }
//        return false;


        // Approach 2: Using for loop with consecutive elements
//        for (int i = 0; i < arr.length - 1; i++) {
//            int actualSum = arr[i] + arr[i + 1];
//            if (actualSum == sum) {
//                System.out.println("Pair found: " + arr[i] + ", " + arr[i + 1]);
//                return true;
//            }
//        }
//        return false;


        // Approach 3: Using nested for loop with all possible pairs
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int actualSum = arr[i] + arr[j];
                if (actualSum == sum) {
                    System.out.println("Pair found: " + arr[i] + ", " + arr[j]);
                    return true;
                }
            }
        }
        return false;

    }
}
