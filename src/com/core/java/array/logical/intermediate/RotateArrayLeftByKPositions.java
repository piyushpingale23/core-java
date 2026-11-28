package com.core.java.array.logical.intermediate;

import java.util.Arrays;
import java.util.Scanner;

public class RotateArrayLeftByKPositions {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] array = {1, 2, 3, 4, 5, 6};
        System.out.println("Before rotation: " + Arrays.toString(array));
        int[] newArray = new int[array.length];

        System.out.print("Enter k positions: ");
        int k = sc.nextInt();

        int kPosition = 0;
        for (int i = 0; i < array.length; i++) {
            kPosition = i;
            if (k == array[i]) {
                break;
            }
        }
        System.out.println("k element index position: " + kPosition);
        int newArrayIndex = 0;
        for (int i = kPosition + 1; i < array.length; i++) {
            newArray[newArrayIndex] = array[i];
            newArrayIndex ++;
        }
        for (int i = 0; i <= kPosition; i ++) {
            newArray[newArrayIndex] = array[i];
            newArrayIndex ++;
        }
        System.out.println("After rotation: " + Arrays.toString(newArray));


//        // Handle k greater than array length
//        k = k % n;
//        System.out.println("Before rotation: " + Arrays.toString(array));
//        int[] temp = new int[array.length];
//        // Copy elements from index k to the start
//        for (int i = 0; i < array.length - k; i++) {
//            temp[i] = array[i + k];
//        }
//        // Copy the first k elements to the end
//        for (int i = 0; i < k; i++) {
//            temp[array.length - k + i] = array[i];
//        }
//        // Copy temporary array back to original array
//        for (int i = 0; i < array.length; i++) {
//            array[i] = temp[i];
//        }
//        System.out.println("After rotation: " + Arrays.toString(array));

        sc.close();
    }
}