package com.core.java.array.logical.intermediate;

import java.util.LinkedHashMap;
import java.util.Map;

public class FindFirstNonRepeatingElement {

    public static void main(String[] args) {

        int[] arr = {10, 5, 3, 4, 3, 5, 6};
        int firstNonRepeatingElement = findFirstNonRepeatingElement(arr);
        if (firstNonRepeatingElement != -1) {
            System.out.println("The first non-repeating element is: " + firstNonRepeatingElement);
        } else {
            System.out.println("No non-repeating elements found.");
        }
    }

    private static int findFirstNonRepeatingElement(int[] arr) {

        // A simple approach to find the first non-repeating element in an array
        for (int i = 0; i < arr.length; i++) {
            boolean isRepeating = false;
            for (int j = 0; j < arr.length; j++) {
                if (i != j && arr[i] == arr[j]) {
                    isRepeating = true;
                    break;
                }
            }
            if (!isRepeating) {
                return arr[i];
            }
        }
        return -1; // Return -1 if no non-repeating element is found

        //An optimized approach to find the first non-repeating element in an array using a LinkedHashMap
//        Map<Integer, Integer> frequencyMap = new LinkedHashMap<>();
//        for (int num : arr) {
//            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
//        }
//        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
//            if (entry.getValue() == 1) {
//                return entry.getKey();
//            }
//        }
//        return -1;
    }
}
