package com.core.java.array.logical.intermediate;

public class RemoveDuplicatesFromUnsortedArray {

    public static void main(String[] args) {
        int[] arr = {4, 2, 3, 2, 1, 4, 5, 3};
        int n = arr.length;

        // Remove duplicates from the array
        int[] result = removeDuplicates(arr, n);

        // Print the result
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }

    private static int[] removeDuplicates(int[] arr, int n) {
        // Create a temporary array to store unique elements
        int[] temp = new int[n];
        int j = 0;

        // Traverse the input array
        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;

            // Check if the current element is already in the temp array
            for (int k = 0; k < j; k++) {
                if (arr[i] == temp[k]) {
                    isDuplicate = true;
                    break;
                }
            }

            // If not a duplicate, add it to the temp array
            if (!isDuplicate) {
                temp[j++] = arr[i];
            }
        }

        // Create a new array with the size of unique elements
        int[] result = new int[j];
        for (int i = 0; i < j; i++) {
            result[i] = temp[i];
        }

        return result;
    }
}
