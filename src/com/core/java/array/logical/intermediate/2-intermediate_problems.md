
# Intermediate Array Problems

**Total Problems:** 45

**Java Package:** `com.core.java.array.logical.intermediate`

---

## 1. Array Manipulation and Rearrangement

### 1. Move All Negative Numbers to the Beginning

**Class Name:** `MoveNegativeNumbersToBeginning`

**Problem Statement:**

Given an integer array containing positive numbers, negative numbers and zeros, rearrange the array so that all negative numbers appear at the beginning, followed by all non-negative numbers.

**Example:**

- Input: `[1, -2, 3, -4, 0, -5, 6]`
- Output: `[-2, -4, -5, 1, 3, 0, 6]`

**Note:** The relative order of elements does not need to be maintained.

### 2. Move All Zeros to the End (Maintain Order)

**Class Name:** `MoveZerosToEnd`

**Problem Statement:**

Given an integer array, move all zeros to the end of the array while maintaining the relative order of non-zero elements.

**Example:**

- Input: `[0, 1, 0, 3, 12, 0, 5]`
- Output: `[1, 3, 12, 5, 0, 0, 0]`

### 3. Move All Zeros to the Beginning

**Class Name:** `MoveZerosToBeginning`

**Problem Statement:**

Given an integer array, move all zeros to the beginning of the array while maintaining the relative order of non-zero elements.

**Example:**

- Input: `[1, 0, 2, 0, 3, 4]`
- Output: `[0, 0, 1, 2, 3, 4]`

### 4. Separate Even and Odd Numbers

**Class Name:** `SeparateEvenAndOddNumbers`

**Problem Statement:**

Given an integer array, rearrange the elements so that all even numbers appear before all odd numbers.

**Example:**

- Input: `[1, 2, 3, 4, 5, 6]`
- Output: `[2, 4, 6, 1, 5, 3]`

**Note:** The relative order of even and odd elements does not need to be maintained.

### 5. Rearrange Positive and Negative Numbers Alternately

**Class Name:** `RearrangePositiveNegativeAlternately`

**Problem Statement:**

Given an integer array containing positive and negative numbers, rearrange the elements so that positive and negative numbers appear alternately.

**Example:**

- Input: `[1, 2, -3, -4, 5, -6]`
- Output: `[1, -3, 2, -4, 5, -6]`

**Note:** Define how to handle unequal counts of positive and negative numbers. Treat zeros separately.

### 6. Rotate Array Left by K Positions

**Class Name:** `RotateArrayLeftByKPositions`

**Problem Statement:**

Given an integer array and a positive integer K, rotate the array to the left by K positions. Elements removed from the beginning should be placed at the end.

**Example:**

- Input: `array = [1, 2, 3, 4, 5, 6]`, `k = 2`
- Output: `[3, 4, 5, 6, 1, 2]`

### 7. Rotate Array Right by K Positions

**Class Name:** `RotateArrayRightByKPositions`

**Problem Statement:**

Given an integer array and a positive integer K, rotate the array to the right by K positions. Elements removed from the end should be placed at the beginning.

**Example:**

- Input: `array = [1, 2, 3, 4, 5, 6]`, `k = 2`
- Output: `[5, 6, 1, 2, 3, 4]`

### 8. Reverse Array in Groups of K

**Class Name:** `ReverseArrayInGroupsOfK`

**Problem Statement:**

Given an integer array and a positive integer K, reverse every consecutive group of K elements. If the last group contains fewer than K elements, reverse that group as well.

**Example:**

- Input: `array = [1, 2, 3, 4, 5, 6, 7, 8]`, `k = 3`
- Output: `[3, 2, 1, 6, 5, 4, 8, 7]`

### 9. Rearrange Array in Maximum-Minimum Form

**Class Name:** `RearrangeArrayInMaxMinForm`

**Problem Statement:**

Given an array sorted in ascending order, rearrange it so that the maximum element appears first, the minimum element appears second, the second maximum appears third, the second minimum appears fourth, and so on.

**Example:**

- Input: `[1, 2, 3, 4, 5, 6, 7]`
- Output: `[7, 1, 6, 2, 5, 3, 4]`

### 10. Sort Array Containing Only 0s, 1s and 2s

**Class Name:** `SortArrayOfZerosOnesAndTwos`

**Problem Statement:**

Given an integer array containing only 0s, 1s and 2s, sort the array in ascending order without using a built-in sorting method.

**Example:**

- Input: `[2, 0, 1, 2, 1, 0, 1]`
- Output: `[0, 0, 1, 1, 1, 2, 2]`

**Suggested Technique:** Dutch National Flag Algorithm.

---

## 2. Searching and Element Finding

### 11. Find the Second-Smallest Element

**Class Name:** `FindSecondSmallestElement`

**Problem Statement:**

Given an integer array, find the second-smallest distinct element. If the array contains fewer than two distinct elements, report that no second-smallest element exists.

**Example:**

- Input: `[4, 1, 2, 1, 3]`
- Output: `2`

### 12. Find the Kth Largest Element

**Class Name:** `FindKthLargestElement`

**Problem Statement:**

Given an integer array and an integer K, find the element that would appear at position K when the array is sorted in descending order. Duplicate values count as separate positions.

**Example:**

- Input: `array = [3, 2, 1, 5, 6, 4]`, `k = 2`
- Output: `5`

**Note:** K must be between 1 and the array length.

### 13. Find the Kth Smallest Element

**Class Name:** `FindKthSmallestElement`

**Problem Statement:**

Given an integer array and an integer K, find the element that would appear at position K when the array is sorted in ascending order. Duplicate values count as separate positions.

**Example:**

- Input: `array = [7, 10, 4, 3, 20, 15]`, `k = 3`
- Output: `7`

### 14. Find All Duplicate Elements

**Class Name:** `FindAllDuplicateElements`

**Problem Statement:**

Given an integer array, identify all distinct elements that occur more than once. Print each duplicate value only once.

**Example:**

- Input: `[1, 2, 3, 2, 4, 1, 1, 5]`
- Output: `1, 2`

- Frequency of 1: `3`
- Frequency of 2: `2`

### 15. Find the First Repeating Element

**Class Name:** `FindFirstRepeatingElement`

**Problem Statement:**

Given an integer array, find the element whose first occurrence has the smallest index among all elements that appear more than once.

**Example:**

- Input: `[10, 5, 3, 4, 3, 5, 6]`
- Output: `5`

**Explanation:** The first occurrence of 5 is at index 1, while the first occurrence of 3 is at index 2.

### 16. Find the First Non-Repeating Element

**Class Name:** `FindFirstNonRepeatingElement`

**Problem Statement:**

Given an integer array, find the first element from left to right that occurs exactly once in the entire array.

**Example:**

- Input: `[4, 5, 1, 2, 1, 4, 5]`
- Output: `2`

### 17. Find the Most Frequent Element

**Class Name:** `FindMostFrequentElement`

**Problem Statement:**

Given an integer array, find the element that occurs the maximum number of times. If multiple elements have the same maximum frequency, return the one whose first occurrence is earliest.

**Example:**

- Input: `[1, 3, 2, 3, 4, 1, 3]`
- Output: `3`
- Frequency: `3`

### 18. Find the Majority Element

**Class Name:** `FindMajorityElement`

**Problem Statement:**

Given an integer array of length N, find the element that appears strictly more than N/2 times. If no such element exists, report that there is no majority element.

**Example:**

- Input: `[2, 2, 1, 2, 2, 3, 2]`
- Output: `2`

- Frequency: `5`
- Array length: `7`

### 19. Find the Missing and Repeating Numbers

**Class Name:** `FindMissingAndRepeatingNumbers`

**Problem Statement:**

Given an array containing numbers from 1 to N, one number is missing and another number appears twice. Find both the missing and repeating numbers.

**Example:**

- Input: `[1, 2, 3, 5, 5]`
- Output:
    - Missing number: `4`
    - Repeating number: `5`

### 20. Find a Pair with a Given Sum

**Class Name:** `FindPairWithGivenSum`

**Problem Statement:**

Given an integer array and a target sum, find two elements whose sum equals the target value.

**Example:**

- Input: `array = [2, 7, 11, 15]`, `target = 9`
- Output: `2, 7`

---

## 3. Two-Pointer Problems

### 21. Find All Pairs with a Given Sum in a Sorted Array

**Class Name:** `FindPairsWithGivenSumInSortedArray`

**Problem Statement:**

Given a sorted integer array and a target sum, find all pairs of elements whose sum equals the target value.

**Example:**

- Input: `array = [1, 2, 3, 4, 5, 6, 7]`, `target = 8`
- Output:
    - `(1, 7)`
    - `(2, 6)`
    - `(3, 5)`

### 22. Find a Triplet with a Given Sum

**Class Name:** `FindTripletWithGivenSum`

**Problem Statement:**

Given an integer array and a target sum, find three elements whose sum equals the target value.

**Example:**

- Input: `array = [1, 4, 2, 6, 3, 5]`, `target = 12`
- Output: `(1, 5, 6)`

### 23. Find the Closest Pair to a Target Sum

**Class Name:** `FindClosestPairToTargetSum`

**Problem Statement:**

Given a sorted integer array and a target sum, find the pair of elements whose sum has the smallest absolute difference from the target value.

**Example:**

- Input: `array = [1, 2, 4, 6, 8]`, `target = 11`
- Output: `(4, 6)`
- Pair sum: `10`
- Difference: `1`

### 24. Remove Duplicates from an Unsorted Array

**Class Name:** `RemoveDuplicatesFromUnsortedArray`

**Problem Statement:**

Given an unsorted integer array, remove duplicate elements while preserving the first occurrence of each element.

**Example:**

- Input: `[4, 2, 4, 1, 2, 3, 1]`
- Output: `[4, 2, 1, 3]`

### 25. Merge Two Sorted Arrays

**Class Name:** `MergeTwoSortedArrays`

**Problem Statement:**

Given two arrays sorted in ascending order, merge them into a single array that is also sorted in ascending order.

**Example:**

- Input:
    - `array1 = [1, 3, 5, 7]`
    - `array2 = [2, 4, 6, 8]`
- Output: `[1, 2, 3, 4, 5, 6, 7, 8]`

### 26. Find the Intersection of Two Sorted Arrays

**Class Name:** `FindIntersectionOfSortedArrays`

**Problem Statement:**

Given two sorted integer arrays, find the elements that are present in both arrays.

**Example:**

- Input:
    - `array1 = [1, 2, 3, 4, 5]`
    - `array2 = [2, 4, 6, 8]`
- Output: `[2, 4]`

**Note:** For this problem, report each common distinct value only once.

### 27. Find the Union of Two Sorted Arrays

**Class Name:** `FindUnionOfSortedArrays`

**Problem Statement:**

Given two sorted integer arrays, find the union of both arrays. The union contains all distinct elements present in either array, arranged in ascending order.

**Example:**

- Input:
    - `array1 = [1, 2, 3, 4]`
    - `array2 = [3, 4, 5, 6]`
- Output: `[1, 2, 3, 4, 5, 6]`

---

## 4. Subarray and Sliding Window Problems

**Note:** These problems are particularly important for technical interviews.

### 28. Find the Maximum Sum of a Subarray of Size K

**Class Name:** `FindMaximumSumSubarrayOfSizeK`

**Problem Statement:**

Given an integer array and a positive integer K, find the maximum sum of any contiguous subarray containing exactly K elements.

**Example:**

- Input: `array = [2, 1, 5, 1, 3, 2]`, `k = 3`
- Output: `9`
- Subarray: `[5, 1, 3]`

### 29. Find the Minimum Sum of a Subarray of Size K

**Class Name:** `FindMinimumSumSubarrayOfSizeK`

**Problem Statement:**

Given an integer array and a positive integer K, find the minimum sum of any contiguous subarray containing exactly K elements.

**Example:**

- Input: `array = [2, 1, 5, 1, 3, 2]`, `k = 3`
- Output: `6`
- Subarray: `[2, 1, 3]` is not contiguous; the correct minimum contiguous subarray is `[1, 5, 1]` with sum `7`.

### 30. Find the Maximum Sum Contiguous Subarray

**Class Name:** `FindMaximumSubarraySum`

**Problem Statement:**

Given an integer array containing positive and negative numbers, find the contiguous subarray with the maximum possible sum.

**Example:**

- Input: `[-2, 1, -3, 4, -1, 2, 1, -5, 4]`
- Output: `6`
- Subarray: `[4, -1, 2, 1]`

**Suggested Technique:** Kadane's Algorithm.

### 31. Find the Minimum Sum Contiguous Subarray

**Class Name:** `FindMinimumSubarraySum`

**Problem Statement:**

Given an integer array containing positive and negative numbers, find the contiguous subarray with the minimum possible sum.

**Example:**

- Input: `[3, -4, 2, -3, -1, 7, -5]`
- Output: `-6`
- Subarray: `[-4, 2, -3, -1]`

### 32. Find a Subarray with a Given Sum

**Class Name:** `FindSubarrayWithGivenSum`

**Problem Statement:**

Given an array of positive integers and a target sum, find a contiguous subarray whose elements add up exactly to the target value.

**Example:**

- Input: `array = [1, 4, 20, 3, 10, 5]`, `target = 33`
- Output: `[20, 3, 10]`

### 33. Find the Longest Subarray with a Given Sum

**Class Name:** `FindLongestSubarrayWithGivenSum`

**Problem Statement:**

Given an array of positive integers and a target sum, find the longest contiguous subarray whose elements add up exactly to the target value.

**Example:**

- Input: `array = [1, 2, 1, 1, 1, 3, 2]`, `target = 5`
- Output: `[1, 1, 1, 2]`
- Length: `4`

### 34. Find the Smallest Subarray with Sum Greater Than K

**Class Name:** `FindSmallestSubarrayWithSumGreaterThanK`

**Problem Statement:**

Given an array of positive integers and a target value K, find the minimum length of a contiguous subarray whose sum is strictly greater than K.

**Example:**

- Input: `array = [1, 4, 45, 6, 0, 19]`, `k = 51`
- Output: `3`
- Subarray: `[4, 45, 6]`
- Sum: `55`

### 35. Find the Maximum Product Subarray

**Class Name:** `FindMaximumProductSubarray`

**Problem Statement:**

Given an integer array containing positive numbers, negative numbers and zeros, find the contiguous subarray having the maximum product.

**Example:**

- Input: `[2, 3, -2, 4]`
- Output: `6`
- Subarray: `[2, 3]`

---

## 5. Array Mathematical and Logical Problems

### 36. Find the Equilibrium Index

**Class Name:** `FindEquilibriumIndex`

**Problem Statement:**

Given an integer array, find an index where the sum of all elements before that index equals the sum of all elements after that index.

**Example:**

- Input: `[1, 3, 5, 2, 2]`
- Output: `2`

**Explanation:**

- Left sum: `1 + 3 = 4`
- Right sum: `2 + 2 = 4`

**Note:** Use zero-based indexing.

### 37. Find Leaders in an Array

**Class Name:** `FindLeadersInArray`

**Problem Statement:**

Given an integer array, find all elements that are greater than or equal to every element to their right. The last element is always a leader.

**Example:**

- Input: `[16, 17, 4, 3, 5, 2]`
- Output: `[17, 5, 2]`

### 38. Find the Product of Array Elements Except Self

**Class Name:** `ProductOfArrayExceptSelf`

**Problem Statement:**

Given an integer array, create a result array where each element at index `i` contains the product of all elements in the original array except the element at index `i`.

**Example:**

- Input: `[1, 2, 3, 4]`
- Output: `[24, 12, 8, 6]`

**Note:** Try solving without using division.

### 39. Find the Maximum Difference Between Two Elements

**Class Name:** `FindMaximumDifferenceInArray`

**Problem Statement:**

Given an integer array, find the maximum difference `array[j] - array[i]`, where `j > i`. In other words, the larger element must appear after the smaller element.

**Example:**

- Input: `[2, 3, 10, 6, 4, 8, 1]`
- Output: `8`
- Calculation: `10 - 2 = 8`

### 40. Find the Longest Consecutive Sequence

**Class Name:** `FindLongestConsecutiveSequence`

**Problem Statement:**

Given an unsorted integer array, find the length of the longest sequence of consecutive integer values. The elements do not need to be adjacent in the original array.

**Example:**

- Input: `[100, 4, 200, 1, 3, 2]`
- Output: `4`
- Sequence: `[1, 2, 3, 4]`

### 41. Find the Maximum Profit from One Stock Transaction

**Class Name:** `FindMaximumStockProfit`

**Problem Statement:**

Given an array where each element represents a stock price on a particular day, find the maximum profit possible by buying the stock once and selling it on a later day.

**Example:**

- Input: `[7, 1, 5, 3, 6, 4]`
- Output: `5`
- Buy price: `1`
- Sell price: `6`
- Maximum profit: `5`

**Note:** If no profitable transaction is possible, return `0`.

### 42. Find the Next Greater Element

**Class Name:** `FindNextGreaterElement`

**Problem Statement:**

Given an integer array, find the next greater element for every element. The next greater element is the first element to the right that is strictly greater than the current element.

If no greater element exists to the right, return `-1` for that position.

**Example:**

- Input: `[4, 5, 2, 10, 8]`
- Output: `[5, 10, 10, -1, -1]`

### 43. Trapping Rainwater

**Class Name:** `TrappingRainWater`

**Problem Statement:**

Given an array representing the heights of vertical bars, calculate the total amount of rainwater that can be trapped between the bars after rainfall.

Each bar has a width of one unit.

**Example:**

- Input: `[3, 0, 2, 0, 4]`
- Output: `7`

### 44. Find the Maximum Circular Subarray Sum

**Class Name:** `FindMaximumCircularSubarraySum`

**Problem Statement:**

Given an integer array arranged in a circular manner, find the maximum possible sum of a non-empty contiguous subarray. In a circular array, the subarray can wrap around from the last element to the first element.

**Example:**

- Input: `[5, -3, 5]`
- Output: `10`
- Circular subarray: `[5, 5]`

### 45. Find the Longest Mountain in an Array

**Class Name:** `FindLongestMountainInArray`

**Problem Statement:**

Given an integer array, find the length of the longest contiguous subarray that first strictly increases and then strictly decreases.

A valid mountain must contain:
- At least one increasing step.
- At least one decreasing step.
- A peak element that is greater than both its neighbours.

**Example:**

- Input: `[2, 1, 4, 7, 3, 2, 5]`
- Output: `5`
- Longest mountain: `[1, 4, 7, 3, 2]`

---

## Recommended Learning Order

| Stage | Topics                               | Problems |
|-------|--------------------------------------|----------|
| 1     | Array Manipulation and Rearrangement | 1–10     |
| 2     | Searching and Element Finding        | 11–20    |
| 3     | Two-Pointer Technique                | 21–27    |
| 4     | Subarray and Sliding Window          | 28–35    |
| 5     | Mathematical and Logical Problems    | 36–45    |

## Important Techniques to Learn

| Technique                  | Relevant Problems     |
|----------------------------|-----------------------|
| Two Pointers               | 1, 2, 3, 4, 21–27, 43 |
| Sliding Window             | 28, 29, 32, 33, 34    |
| Kadane's Algorithm         | 30, 31, 44            |
| Dutch National Flag        | 10                    |
| Prefix and Suffix Products | 36, 38                |
| Greedy Approach            | 39, 41                |
| Monotonic Stack            | 42                    |
| Array Traversal            | All problems          |
