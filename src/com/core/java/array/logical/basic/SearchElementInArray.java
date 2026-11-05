package com.core.java.array.logical.basic;

import java.util.Scanner;

public class SearchElementInArray {

    public static void main(String[] args) {

        int[] array = {10, 20, 30, 40, 50};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter target element: ");
        int target = sc.nextInt();

        int targetIndex = -1;

        for (int i = 0; i < array.length; i ++) {
            if (target == array[i]) {
                targetIndex = i;
                break;
            }
        }

        if (targetIndex == -1) {
            System.out.println(target + " is not present in array");
        } else System.out.println(target + " is present at " + targetIndex + " index in array");
    }
}
