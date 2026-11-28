package com.core.java.array.logical.intermediate;

import java.util.*;

public class FindAllDuplicateElements {

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5, 2, 3, 6, 7, 8, 9, 1 };

        System.out.print("Duplicate elements in the array: ");
        findDuplicates(arr);
    }

    private static void findDuplicates(int[] arr) {

        // Approach: Use a nested loop to compare each element with the rest of the elements in the array.
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                    break;
                }
            }
        }

        // Approach: Use a visited array to keep track of the elements that have already been checked for duplicates.
        boolean[] visited = new boolean[arr.length];
        System.out.print("\nDuplicate elements in the array (using visited array): ");
        for (int i = 0; i < arr.length; i++) {
            if (!visited[i]) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        System.out.print(arr[i] + " ");
                        visited[j] = true;
                        break;
                    }
                }
            }
        }

        // Approach: Use a HashSet to store the elements that have already been seen and check for duplicates.
        HashSet<Integer> set = new HashSet<>();
        System.out.print("\nDuplicate elements in the array (using HashSet): ");
        for (int i = 0; i < arr.length; i++) {
            if (!set.add(arr[i])) {
                System.out.print(arr[i] + " ");
            }
        }


        // Approach: Use a HashMap to store the frequency of each element and print the elements with frequency greater than 1.
        HashMap<Integer, Integer> map = new HashMap<>();
        System.out.print("\nDuplicate elements in the array (using HashMap): ");
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.print(entry.getKey() + " ");
            }
        }

    }
}
