
package com.core.java.array.logical.intermediate;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArrayInGroupsOfK {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] array = {1, 2, 3, 4, 5, 6, 7, 8};

        System.out.println("Before ReverseArrayInGroupsOfK: " + Arrays.toString(array));

        int[] newArray = new int[array.length];

        System.out.print("Enter k                       : ");
        int k = sc.nextInt();

        if (k <= 0) {
            System.out.println("k must be greater than 0");
            sc.close();
            return;
        }

        int i = 0;

        while (i < array.length) {

            // Calculate the actual group size.
            int groupSize = Math.min(k, array.length - i);

            int[] kArray = new int[groupSize];

            int index = 0;

            // Reverse the current group.
            for (int j = i + groupSize - 1; j >= i; j--) {
                kArray[index] = array[j];
                index++;
            }

            // Merge the reversed group into the new array.
            mergeBothArrays(kArray, newArray, i);

            i += k;
        }

        System.out.println("After ReverseArrayInGroupsOfK : " + Arrays.toString(newArray));

        sc.close();
    }

    private static void mergeBothArrays(int[] kArray, int[] newArray, int startIndex) {

        for (int i = 0; i < kArray.length; i++) {
            newArray[startIndex + i] = kArray[i];
        }
    }
}
