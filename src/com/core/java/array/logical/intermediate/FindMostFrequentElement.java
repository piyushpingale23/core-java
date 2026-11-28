package com.core.java.array.logical.intermediate;

public class FindMostFrequentElement {

    public static void main(String[] args) {
        int[] arr = {10, 5, 3, 4, 3, 5, 6, 5};
        int mostFrequentElement = findMostFrequentElement(arr);
        if (mostFrequentElement != -1) {
            System.out.println("The most frequent element is: " + mostFrequentElement);
        } else {
            System.out.println("No elements found.");
        }
    }

    private static int findMostFrequentElement(int[] arr) {
        int maxCount = 0;
        int mostFrequent = -1;

        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                mostFrequent = arr[i];
            }
        }
        return mostFrequent;
    }
}
