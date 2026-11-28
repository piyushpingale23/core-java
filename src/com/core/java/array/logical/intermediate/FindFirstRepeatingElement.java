package com.core.java.array.logical.intermediate;

import java.util.*;

public class FindFirstRepeatingElement {

    public static void main(String[] args) {

        int[] arr = {10, 5, 3, 4, 3, 5, 6};
        int firstRepeatingElement = findFirstRepeatingElement(arr);
        if (firstRepeatingElement != -1) {
            System.out.println("The first repeating element is: " + firstRepeatingElement);
        } else {
            System.out.println("No repeating elements found.");
        }
    }

    private static int findFirstRepeatingElement(int[] arr) {

        // A simple approach to find the first repeating element in an array
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return arr[i];
                }
            }
        }
        return -1; // Return -1 if no repeating element is found


        // An optimized approach to find the first repeating element in an array using a LinkedHashMap
//        Map<Integer, Integer> frequencyMap = new LinkedHashMap<>();
//        for (int num : arr) {
//            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
//        }
//
//        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
//            if (entry.getValue() > 1) {
//                return entry.getKey();
//            }
//        }
//        return -1;
    }
}
