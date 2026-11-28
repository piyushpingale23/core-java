package com.core.java.array.logical.intermediate;

public class FindPairsWithGivenSumInSortedArray {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int sum = 6;
        findPairsWithGivenSum(arr, sum);
    }

    private static void findPairsWithGivenSum(int[] arr, int sum) {

        // Approach: Nested for loop to find all pairs with given sum
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int actualSum = arr[i] + arr[j];
                if (actualSum == sum) {
                    System.out.println("Pair found: " + arr[i] + ", " + arr[j]);
                    break;
                }
            }
        }
        System.out.println("--------------------");


        // Approach: Two pointer technique to find all pairs with given sum in sorted array
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int actualSum = arr[left] + arr[right];
            if (actualSum == sum) {
                System.out.println("Pair found: " + arr[left] + ", " + arr[right]);
                left++;
                right--;
            } else if (actualSum < sum) {
                left++;
            } else {
                right--;
            }
        }

    }
}
