package com.core.java.array.logical.intermediate;

public class FindMissingAndRepeatingNumbers {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 5};
        findMissingAndRepeating(arr);
    }

    private static void findMissingAndRepeating(int[] arr) {
        int n = arr.length;
        int repeating = -1;
        int missing = -1;

        // Calculate the expected sum and sum of squares
        long expectedSum = (long) n * (n + 1) / 2;
        long expectedSumOfSquares = (long) n * (n + 1) * (2 * n + 1) / 6;

        long actualSum = 0;
        long actualSumOfSquares = 0;

        for (int num : arr) {
            actualSum += num;
            actualSumOfSquares += (long) num * num;
        }

        long sumDifference = expectedSum - actualSum; // missing - repeating
        long squareDifference = expectedSumOfSquares - actualSumOfSquares; // missing^2 - repeating^2

        // Using the equations:
        // missing - repeating = sumDifference
        // missing^2 - repeating^2 = squareDifference
        // => (missing + repeating)(missing - repeating) = squareDifference
        // => (missing + repeating) * sumDifference = squareDifference
        // => missing + repeating = squareDifference / sumDifference

        long sumPlusRepeating = squareDifference / sumDifference;

        // Now we have two equations:
        // missing - repeating = sumDifference
        // missing + repeating = sumPlusRepeating

        // Solving these two equations:
        missing = (int) ((sumDifference + sumPlusRepeating) / 2);
        repeating = (int) (sumPlusRepeating - missing);

        System.out.println("Missing number: " + missing);
        System.out.println("Repeating number: " + repeating);
    }
}
