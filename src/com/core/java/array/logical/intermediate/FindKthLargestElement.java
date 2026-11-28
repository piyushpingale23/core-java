
package com.core.java.array.logical.intermediate;

import java.util.Scanner;

public class FindKthLargestElement {

    public static void main(String[] args) {

        int[] arr = { 3, 2, 1, 5, 6, 4 };

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the value of k: ");
        int k = scanner.nextInt();

        if (k < 1 || k > arr.length) {
            System.out.println("Invalid value of k");
        } else {
            int result = findKthLargest(arr, k);
            System.out.println("The " + k + " largest element is: " + result);
        }

        scanner.close();
    }

    private static int findKthLargest(int[] arr, int k) {

        // Repeat the process K times
        for (int i = 0; i < k; i++) {

            // Assume the current position has the largest element
            int maxIndex = i;

            // Find the largest element in the remaining array
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }

            // Swap the largest element with the current position
            int temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
        }

        // Return the Kth largest element
        return arr[k - 1];
    }
}
