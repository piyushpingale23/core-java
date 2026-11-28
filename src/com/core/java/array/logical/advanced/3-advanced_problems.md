
# Advanced Array Problems

**Total Problems:** 40

**Java Package:** `com.core.java.array.logical.advanced`

---

## 1. Advanced Array Manipulation and Rearrangement

### 1. Rearrange Array Elements by Sign

**Class Name:** `RearrangeArrayElementsBySign`

**Problem Statement:**

Given an integer array containing equal numbers of positive and negative elements, rearrange the elements so that positive and negative numbers appear alternately, starting with a positive number.

Maintain the relative order of positive elements and negative elements.

**Example:**

- Input: `[3, 1, -2, -5, 2, -4]`
- Output: `[3, -2, 1, -5, 2, -4]`

### 2. Wiggle Sort

**Class Name:** `WiggleSort`

**Problem Statement:**

Given an integer array, rearrange it so that the elements follow the pattern:

`arr[0] <= arr[1] >= arr[2] <= arr[3] >= arr[4] ...`

**Example:**

- Input: `[3, 5, 2, 1, 6, 4]`
- Output: `[3, 5, 1, 6, 2, 4]`

### 3. Wiggle Sort II

**Class Name:** `WiggleSortII`

**Problem Statement:**

Given an integer array, rearrange its elements so that they follow the pattern:

`arr[0] < arr[1] > arr[2] < arr[3] > arr[4] ...`

**Example:**

- Input: `[1, 5, 1, 1, 6, 4]`
- Output: `[1, 6, 1, 5, 1, 4]`

**Note:** Assume the input allows a valid arrangement.

### 4. Next Permutation

**Class Name:** `NextPermutation`

**Problem Statement:**

Given an array representing a permutation of numbers, rearrange it into the next lexicographically greater permutation.

If no greater permutation exists, rearrange the array into ascending order.

**Example 1:**

- Input: `[1, 2, 3]`
- Output: `[1, 3, 2]`

**Example 2:**

- Input: `[3, 2, 1]`
- Output: `[1, 2, 3]`

### 5. Merge Overlapping Intervals

**Class Name:** `MergeOverlappingIntervals`

**Problem Statement:**

Given a collection of intervals, merge all intervals that overlap and return the resulting non-overlapping intervals.

**Example:**

- Input: `[[1, 3], [2, 6], [8, 10], [15, 18]]`
- Output: `[[1, 6], [8, 10], [15, 18]]`

### 6. Insert an Interval

**Class Name:** `InsertInterval`

**Problem Statement:**

Given a sorted list of non-overlapping intervals and a new interval, insert the new interval into the list and merge any overlapping intervals.

**Example:**

- Input:
    - `intervals = [[1, 3], [6, 9]]`
    - `newInterval = [2, 5]`
- Output: `[[1, 5], [6, 9]]`

### 7. Find the Minimum Number of Platforms Required

**Class Name:** `FindMinimumNumberOfPlatforms`

**Problem Statement:**

Given the arrival and departure times of trains at a railway station, find the minimum number of platforms required so that no train has to wait.

**Example:**

- Arrival: `[900, 940, 950, 1100, 1500, 1800]`
- Departure: `[910, 1200, 1120, 1130, 1900, 2000]`
- Output: `3`

---

## 2. Advanced Two-Pointer Problems

### 8. Container With Most Water

**Class Name:** `ContainerWithMostWater`

**Problem Statement:**

Given an array where each element represents the height of a vertical line, find two lines that together with the x-axis can contain the maximum amount of water.

The distance between the two lines represents the container width.

**Example:**

- Input: `[1, 8, 6, 2, 5, 4, 8, 3, 7]`
- Output: `49`

### 9. Three Sum

**Class Name:** `ThreeSum`

**Problem Statement:**

Given an integer array, find all unique triplets whose sum equals zero.

**Example:**

- Input: `[-1, 0, 1, 2, -1, -4]`
- Output:
    - `[-1, -1, 2]`
    - `[-1, 0, 1]`

**Note:** Duplicate triplets must not appear in the result.

### 10. Four Sum

**Class Name:** `FourSum`

**Problem Statement:**

Given an integer array and a target value, find all unique quadruplets whose sum equals the target.

**Example:**

- Input:
    - `array = [1, 0, -1, 0, -2, 2]`
    - `target = 0`
- Output:
    - `[-2, -1, 1, 2]`
    - `[-2, 0, 0, 2]`
    - `[-1, 0, 0, 1]`

### 11. Trapping Rainwater Using Two Pointers

**Class Name:** `TrappingRainWaterTwoPointers`

**Problem Statement:**

Given an array representing the heights of vertical bars, calculate the total amount of rainwater that can be trapped between the bars.

Solve the problem using the two-pointer technique.

**Example:**

- Input: `[4, 2, 0, 3, 2, 5]`
- Output: `9`

### 12. Sort Colors

**Class Name:** `SortColors`

**Problem Statement:**

Given an array containing only 0s, 1s and 2s, sort the array in ascending order without using a built-in sorting method.

Try solving it in a single traversal.

**Example:**

- Input: `[2, 0, 2, 1, 1, 0]`
- Output: `[0, 0, 1, 1, 2, 2]`

**Suggested Technique:** Dutch National Flag Algorithm.

### 13. Remove Duplicates from Sorted Array II

**Class Name:** `RemoveDuplicatesFromSortedArrayII`

**Problem Statement:**

Given a sorted integer array, remove duplicates in-place so that each distinct element appears at most twice.

Return the new logical length of the modified array.

**Example:**

- Input: `[1, 1, 1, 2, 2, 3]`
- Output: `[1, 1, 2, 2, 3]`
- New logical length: `5`

---

## 3. Advanced Sliding Window Problems

### 14. Longest Substring Without Repeating Characters

**Class Name:** `LongestSubstringWithoutRepeatingCharacters`

**Problem Statement:**

Given a string, find the length of the longest substring that contains no repeating characters.

**Example:**

- Input: `"abcabcbb"`
- Output: `3`
- Longest substring: `"abc"`

### 15. Longest Subarray with At Most K Distinct Elements

**Class Name:** `LongestSubarrayWithAtMostKDistinctElements`

**Problem Statement:**

Given an integer array and an integer K, find the length of the longest contiguous subarray containing at most K distinct elements.

**Example:**

- Input:
    - `array = [1, 2, 1, 2, 3]`
    - `k = 2`
- Output: `4`
- Subarray: `[1, 2, 1, 2]`

### 16. Maximum Number of Ones After Flipping K Zeros

**Class Name:** `MaxConsecutiveOnesAfterFlippingKZeros`

**Problem Statement:**

Given a binary array containing only 0s and 1s, find the maximum number of consecutive ones possible by flipping at most K zeros into ones.

**Example:**

- Input:
    - `array = [1, 1, 0, 0, 1, 1, 1, 0]`
    - `k = 2`
- Output: `7`

### 17. Minimum Size Subarray Sum

**Class Name:** `MinimumSizeSubarraySum`

**Problem Statement:**

Given an array of positive integers and a target value, find the minimum length of a contiguous subarray whose sum is greater than or equal to the target.

If no such subarray exists, return `0`.

**Example:**

- Input:
    - `array = [2, 3, 1, 2, 4, 3]`
    - `target = 7`
- Output: `2`
- Subarray: `[4, 3]`

### 18. Sliding Window Maximum

**Class Name:** `SlidingWindowMaximum`

**Problem Statement:**

Given an integer array and a window size K, find the maximum element in every contiguous window of size K.

**Example:**

- Input:
    - `array = [1, 3, -1, -3, 5, 3, 6, 7]`
    - `k = 3`
- Output: `[3, 3, 5, 5, 6, 7]`

**Suggested Technique:** Monotonic Deque.

### 19. Longest Repeating Character Replacement

**Class Name:** `LongestRepeatingCharacterReplacement`

**Problem Statement:**

Given a string and an integer K, find the length of the longest substring that can be converted into a string containing the same character by replacing at most K characters.

**Example:**

- Input:
    - `string = "AABABBA"`
    - `k = 1`
- Output: `4`

---

## 4. Prefix Sum and Subarray Problems

### 20. Find Subarray with Sum Equal to K

**Class Name:** `FindSubarrayWithSumK`

**Problem Statement:**

Given an integer array containing positive numbers, negative numbers and zeros, find the number of contiguous subarrays whose sum equals K.

**Example:**

- Input:
    - `array = [1, 1, 1]`
    - `k = 2`
- Output: `2`

### 21. Longest Subarray with Sum K

**Class Name:** `LongestSubarrayWithSumK`

**Problem Statement:**

Given an integer array containing positive numbers, negative numbers and zeros, find the length of the longest contiguous subarray whose sum equals K.

**Example:**

- Input:
    - `array = [10, 5, 2, 7, 1, -10]`
    - `k = 15`
- Output: `6`

### 22. Maximum Sum Circular Subarray

**Class Name:** `MaximumSumCircularSubarray`

**Problem Statement:**

Given an integer array arranged in a circular manner, find the maximum sum of a non-empty contiguous subarray. The subarray may wrap around from the end of the array to the beginning.

**Example:**

- Input: `[5, -3, 5]`
- Output: `10`

### 23. Maximum Product Subarray

**Class Name:** `MaximumProductSubarray`

**Problem Statement:**

Given an integer array containing positive numbers, negative numbers and zeros, find the maximum product of any non-empty contiguous subarray.

**Example:**

- Input: `[2, 3, -2, 4]`
- Output: `6`

### 24. Count Subarrays with Equal Number of 0s and 1s

**Class Name:** `CountSubarraysWithEqualZerosAndOnes`

**Problem Statement:**

Given a binary array containing only 0s and 1s, count the number of contiguous subarrays that contain an equal number of zeros and ones.

**Example:**

- Input: `[0, 1, 0, 1]`
- Output: `4`

### 25. Find the Maximum Length of a Subarray with Equal 0s and 1s

**Class Name:** `FindLongestSubarrayWithEqualZerosAndOnes`

**Problem Statement:**

Given a binary array containing only 0s and 1s, find the length of the longest contiguous subarray containing an equal number of zeros and ones.

**Example:**

- Input: `[0, 1, 0, 1, 1, 1, 0]`
- Output: `6`

### 26. Product of Array Except Self

**Class Name:** `ProductOfArrayExceptSelfAdvanced`

**Problem Statement:**

Given an integer array, construct a result array where each element contains the product of all elements except the element at the corresponding index.

Solve the problem without using division and with O(1) auxiliary space, excluding the output array.

**Example:**

- Input: `[1, 2, 3, 4]`
- Output: `[24, 12, 8, 6]`

---

## 5. Hashing and Frequency-Based Problems

### 27. Find the Longest Consecutive Sequence

**Class Name:** `LongestConsecutiveSequence`

**Problem Statement:**

Given an unsorted integer array, find the length of the longest sequence of consecutive numbers.

The consecutive numbers do not need to appear next to each other in the original array.

**Example:**

- Input: `[100, 4, 200, 1, 3, 2]`
- Output: `4`
- Sequence: `[1, 2, 3, 4]`

### 28. Find the Majority Element II

**Class Name:** `FindMajorityElementII`

**Problem Statement:**

Given an integer array of length N, find all elements that appear more than N/3 times.

**Example:**

- Input: `[1, 2, 3, 1, 1, 2, 2]`
- Output: `[1, 2]`

**Suggested Technique:** Extended Boyer-Moore Voting Algorithm.

### 29. Find the Top K Frequent Elements

**Class Name:** `FindTopKFrequentElements`

**Problem Statement:**

Given an integer array and an integer K, find the K elements that occur most frequently.

**Example:**

- Input:
    - `array = [1, 1, 1, 2, 2, 3]`
    - `k = 2`
- Output: `[1, 2]`

### 30. Find All Elements Appearing More Than N/K Times

**Class Name:** `FindElementsAppearingMoreThanNByKTimes`

**Problem Statement:**

Given an integer array of length N and an integer K, find all elements that occur more than N/K times.

**Example:**

- Input:
    - `array = [1, 2, 2, 3, 2, 1, 1]`
    - `k = 3`
- Output: `[1, 2]`

### 31. Find the Longest Zero Sum Subarray

**Class Name:** `FindLongestZeroSumSubarray`

**Problem Statement:**

Given an integer array containing positive numbers, negative numbers and zeros, find the length of the longest contiguous subarray whose sum equals zero.

**Example:**

- Input: `[15, -2, 2, -8, 1, 7, 10, 23]`
- Output: `5`
- Subarray: `[-2, 2, -8, 1, 7]`

---

## 6. Binary Search on Arrays

### 32. Search in a Rotated Sorted Array

**Class Name:** `SearchInRotatedSortedArray`

**Problem Statement:**

Given an array sorted in ascending order and then rotated at an unknown pivot, search for a target element and return its index.

Assume all elements are distinct.

**Example:**

- Input:
    - `array = [4, 5, 6, 7, 0, 1, 2]`
    - `target = 0`
- Output: `4`

### 33. Find the Minimum Element in a Rotated Sorted Array

**Class Name:** `FindMinimumInRotatedSortedArray`

**Problem Statement:**

Given an array sorted in ascending order and then rotated at an unknown pivot, find the minimum element.

Assume all elements are distinct.

**Example:**

- Input: `[4, 5, 6, 7, 0, 1, 2]`
- Output: `0`

### 34. Find the Single Element in a Sorted Array

**Class Name:** `FindSingleElementInSortedArray`

**Problem Statement:**

Given a sorted array where every element appears exactly twice except for one element that appears only once, find the single element.

Solve the problem in O(log n) time.

**Example:**

- Input: `[1, 1, 2, 3, 3, 4, 4, 8, 8]`
- Output: `2`

### 35. Find the Peak Element

**Class Name:** `FindPeakElement`

**Problem Statement:**

Given an integer array, find an element that is strictly greater than its neighbours.

For boundary elements, consider the missing neighbour to be negative infinity.

**Example:**

- Input: `[1, 2, 3, 1]`
- Output: `3`

**Note:** There may be multiple valid peak elements.

### 36. Median of Two Sorted Arrays

**Class Name:** `MedianOfTwoSortedArrays`

**Problem Statement:**

Given two sorted arrays of different or equal lengths, find the median of the combined sorted array.

Try solving the problem in O(log(min(m, n))) time.

**Example 1:**

- Input:
    - `array1 = [1, 3]`
    - `array2 = [2]`
- Output: `2.0`

**Example 2:**

- Input:
    - `array1 = [1, 2]`
    - `array2 = [3, 4]`
- Output: `2.5`

---

## 7. Monotonic Stack and Advanced Array Problems

### 37. Next Greater Element II

**Class Name:** `NextGreaterElementII`

**Problem Statement:**

Given a circular integer array, find the next greater element for every element.

The next greater element is the first element that is strictly greater than the current element when traversing to the right, wrapping around to the beginning when necessary.

If no greater element exists, return `-1`.

**Example:**

- Input: `[1, 2, 1]`
- Output: `[2, -1, 2]`

### 38. Daily Temperatures

**Class Name:** `DailyTemperatures`

**Problem Statement:**

Given an array representing daily temperatures, calculate how many days each day must wait until a warmer temperature occurs.

If no warmer temperature exists in the future, return `0` for that day.

**Example:**

- Input: `[73, 74, 75, 71, 69, 72, 76, 73]`
- Output: `[1, 1, 4, 2, 1, 1, 0, 0]`

### 39. Largest Rectangle in Histogram

**Class Name:** `LargestRectangleInHistogram`

**Problem Statement:**

Given an array representing the heights of histogram bars, find the area of the largest rectangular region that can be formed inside the histogram.

Each bar has a width of one unit.

**Example:**

- Input: `[2, 1, 5, 6, 2, 3]`
- Output: `10`

### 40. Find the Maximum of Minimum for Every Window Size

**Class Name:** `MaximumOfMinimumForEveryWindowSize`

**Problem Statement:**

Given an integer array, find the maximum among the minimum values of every possible contiguous window size.

For each window size from 1 to N:
1. Find the minimum element in every window of that size.
2. Find the maximum among those minimum values.

**Example:**

- Input: `[10, 20, 30, 50, 10, 70, 30]`
- Output: `[70, 30, 20, 10, 10, 10, 10]`

---

## Recommended Learning Order

| Stage | Topics                      | Problems |
|-------|-----------------------------|----------|
| 1     | Advanced Array Manipulation | 1–7      |
| 2     | Advanced Two Pointers       | 8–13     |
| 3     | Sliding Window              | 14–19    |
| 4     | Prefix Sum and Subarrays    | 20–26    |
| 5     | Hashing and Frequency       | 27–31    |
| 6     | Binary Search               | 32–36    |
| 7     | Monotonic Stack             | 37–40    |

## Important Techniques to Learn

| Technique                  | Relevant Problems      |
|----------------------------|------------------------|
| Two Pointers               | 1, 2, 8–13             |
| Sorting + Two Pointers     | 5, 6, 9, 10            |
| Sliding Window             | 14–19                  |
| Prefix Sum                 | 20, 21, 24, 25, 31     |
| Prefix and Suffix Products | 26                     |
| Hashing                    | 20, 21, 27, 29, 30, 31 |
| Boyer-Moore Voting         | 28, 30                 |
| Binary Search              | 32–36                  |
| Monotonic Stack            | 37–40                  |
| Greedy Approach            | 1, 2, 7, 8             |
