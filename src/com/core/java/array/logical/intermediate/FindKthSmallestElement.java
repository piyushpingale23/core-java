package com.core.java.array.logical.intermediate;

import java.util.Scanner;

public class FindKthSmallestElement {

    public static void main(String[] args) {

        int[] arr = { 7, 10, 4, 3, 20, 15 };

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the value of k: ");
        int k = scanner.nextInt();

        if (k < 1 || k > arr.length) {
            System.out.println("Invalid value of k");
        } else {
            int result = findKthSmallest(arr, k);
            System.out.println("The " + k + " smallest element is: " + result);
        }

        scanner.close();
    }

    private static int findKthSmallest(int[] arr, int k) {

        for (int i = 0; i < k; i++) {
            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        return arr[k - 1];

    }
}
