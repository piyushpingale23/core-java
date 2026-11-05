
# Basic Array Problems

**Total Problems:** 23

**Java Package:** `com.core.java.array.logical.basic`

---

## 1. Basic Array Operations

### 1. Calculate Average of Array Elements

**Class Name:** `AverageOfArrayElements`

**Problem Statement:**

Given an integer array, calculate the average of all its elements.

**Example:**

- Input: `[4, 1, 3, 6, 2]`
- Sum: `16`
- Number of elements: `5`
- Output: `3.2`

### 2. Check Whether Two Arrays Are Equal

**Class Name:** `CheckArrayEquality`

**Problem Statement:**

Given two integer arrays, check whether both arrays are equal.

Two arrays are considered equal if:
- Both arrays have the same length.
- Elements at corresponding indexes are equal.

**Example 1:**

- Input:
    - `array1 = [1, 2, 3, 4]`
    - `array2 = [1, 2, 3, 4]`
- Output: `Arrays are equal`

**Example 2:**

- Input:
    - `array1 = [1, 2, 3, 4]`
    - `array2 = [1, 2, 4, 3]`
- Output: `Arrays are not equal`

### 3. Check Whether an Array Is Sorted

**Class Name:** `CheckArrayIsSortedOrNot`

**Problem Statement:**

Given an integer array, check whether the elements are sorted in ascending (non-decreasing) order.

**Example 1:**

- Input: `[1, 2, 3, 4, 5]`
- Output: `Array is sorted`

**Example 2:**

- Input: `[1, 3, 2, 4, 5]`
- Output: `Array is not sorted`

### 4. Copy Array Elements

**Class Name:** `CopyArrayElements`

**Problem Statement:**

Given an integer array, copy all its elements into another array while preserving their original order.

**Example:**

- Input: `[10, 20, 30, 40, 50]`
- Output: `[10, 20, 30, 40, 50]`

### 5. Count Even and Odd Numbers

**Class Name:** `CountEvenAndOddNumbers`

**Problem Statement:**

Given an integer array, count how many elements are even and how many are odd.

**Example:**

- Input: `[1, 2, 3, 4, 5, 6]`
- Even count: `3`
- Odd count: `3`

**Note:** Zero is considered an even number.

### 6. Count Positive, Negative and Zero Numbers

**Class Name:** `CountNumbers`

**Problem Statement:**

Given an integer array containing positive numbers, negative numbers and zeros, count the number of positive elements, negative elements and zeros.

**Example:**

- Input: `[1, -2, 0, 4, -5, 0, 6]`
- Positive count: `3`
- Negative count: `2`
- Zero count: `2`

### 7. Count Occurrences of an Element

**Class Name:** `CountOccurrencesOfAnElement`

**Problem Statement:**

Given an integer array and a target element, count how many times the target element appears in the array.

**Example:**

- Input:
    - `array = [1, 2, 3, 2, 4, 2, 5]`
    - `target = 2`
- Output: `3`

### 8. Count Occurrences of Each Element

**Class Name:** `CountOccurrencesOfEachElement`

**Problem Statement:**

Given an integer array, count and display the frequency of every distinct element.

**Example:**

- Input: `[1, 2, 3, 2, 1, 4, 2]`
- Output:
    - `1 -> 2 times`
    - `2 -> 3 times`
    - `3 -> 1 time`
    - `4 -> 1 time`

---

## 2. Searching and Finding Elements

### 9. Find Common Elements in Two Arrays

**Class Name:** `FindCommonElementsInArrays`

**Problem Statement:**

Given two integer arrays, find the elements that are present in both arrays.

**Example:**

- Input:
    - `array1 = [1, 2, 3, 4, 5]`
    - `array2 = [3, 4, 5, 6, 7]`
- Output: `[3, 4, 5]`

### 10. Find First and Last Occurrence of an Element

**Class Name:** `FindFirstAndLastOccurrence`

**Problem Statement:**

Given an integer array and a target element, find the index of its first occurrence and the index of its last occurrence.

**Example:**

- Input:
    - `array = [1, 2, 3, 2, 4, 2, 5]`
    - `target = 2`
- First occurrence index: `1`
- Last occurrence index: `5`

**Note:** Use zero-based indexing. If the element is not present, return `-1` for both indexes.

### 11. Find the Missing Number

**Class Name:** `FindMissingNumber`

**Problem Statement:**

Given an array containing distinct numbers from `1` to `N`, with exactly one number missing, find the missing number.

**Example:**

- Input: `[1, 2, 4, 5, 6]`
- Output: `3`

**Note:** The array contains N-1 elements, and the numbers belong to the range 1 to N.

### 12. Find the Largest Element in an Array

**Class Name:** `LargestElementInArray`

**Problem Statement:**

Given an integer array, find the largest element present in the array.

**Example:**

- Input: `[10, 25, 5, 40, 15]`
- Output: `40`

### 13. Search an Element in an Array

**Class Name:** `SearchElementInArray`

**Problem Statement:**

Given an integer array and a target element, search for the target element and return its index if it exists. Otherwise, return `-1`.

**Example:**

- Input:
    - `array = [10, 20, 30, 40, 50]`
    - `target = 30`
- Output: `2`

**Suggested Technique:** Linear Search.

---

## 3. Array Manipulation and Modification

### 14. Merge Two Arrays

**Class Name:** `MergeTwoArrays`

**Problem Statement:**

Given two integer arrays, merge all their elements into a new array. Preserve the original order of elements from both arrays.

**Example:**

- Input:
    - `array1 = [1, 2, 3]`
    - `array2 = [4, 5, 6]`
- Output: `[1, 2, 3, 4, 5, 6]`

### 15. Move Zeros to the End

**Class Name:** `MoveZerosToEnd`

**Problem Statement:**

Given an integer array, move all zeros to the end while maintaining the relative order of non-zero elements.

**Example:**

- Input: `[0, 1, 0, 3, 12, 0, 5]`
- Output: `[1, 3, 12, 5, 0, 0, 0]`

### 16. Remove Duplicates from a Sorted Array

**Class Name:** `RemoveDuplicatesFromSortedArray`

**Problem Statement:**

Given a sorted integer array, remove duplicate elements so that each distinct element appears only once.

**Example:**

- Input: `[1, 1, 2, 2, 3, 3, 4, 5, 5]`
- Output: `[1, 2, 3, 4, 5]`
- New logical length: `5`

**Note:** Try performing the operation in-place without creating another array. The remaining positions beyond the new logical length can be ignored.

### 17. Remove a Specific Element from an Array

**Class Name:** `RemoveElementFromArray`

**Problem Statement:**

Given an integer array and a target element, remove all occurrences of that target element from the array while maintaining the relative order of the remaining elements.

**Example:**

- Input:
    - `array = [1, 2, 3, 2, 4, 2, 5]`
    - `target = 2`
- Output: `[1, 3, 4, 5]`
- New logical length: `4`

**Note:** Try performing the operation in-place without creating another array.

### 18. Replace Negative Elements with Zero

**Class Name:** `ReplaceNegativeElementsWithZero`

**Problem Statement:**

Given an integer array, replace every negative element with zero while keeping all non-negative elements unchanged.

**Example:**

- Input: `[1, -2, 3, -4, 5, -6]`
- Output: `[1, 0, 3, 0, 5, 0]`

### 19. Reverse an Array

**Class Name:** `ReverseAnArray`

**Problem Statement:**

Given an integer array, reverse the order of its elements.

**Example:**

- Input: `[1, 2, 3, 4, 5]`
- Output: `[5, 4, 3, 2, 1]`

### 20. Swap the First and Last Elements

**Class Name:** `SwapFirstAndLastElement`

**Problem Statement:**

Given an integer array, swap its first element with its last element.

**Example:**

- Input: `[10, 20, 30, 40, 50]`
- Output: `[50, 20, 30, 40, 10]`

---

## 4. Finding Minimum, Maximum and Calculating Results

### 21. Find the Second-Largest Distinct Element

**Class Name:** `SecondLargestDistinctElement`

**Problem Statement:**

Given an integer array, find the second-largest distinct element.

**Example:**

- Input: `[10, 20, 5, 20, 15]`
- Output: `15`

**Explanation:**

- Largest element: `20`
- Second-largest distinct element: `15`

**Note:** If the array contains fewer than two distinct elements, report that no second-largest element exists.

### 22. Find the Smallest Element in an Array

**Class Name:** `SmallestElementInArray`

**Problem Statement:**

Given an integer array, find the smallest element present in the array.

**Example:**

- Input: `[10, 25, 5, 40, 15]`
- Output: `5`

### 23. Calculate the Sum of All Array Elements

**Class Name:** `SumOfAllArrayElements`

**Problem Statement:**

Given an integer array, calculate the sum of all its elements.

**Example:**

- Input: `[10, 20, 30, 40, 50]`
- Output: `150`

---

## Recommended Learning Order

| Stage | Topics                              | Problems |
|-------|-------------------------------------|----------|
| 1     | Basic Array Operations              | 1–8      |
| 2     | Searching and Finding Elements      | 9–13     |
| 3     | Array Manipulation and Modification | 14–20    |
| 4     | Minimum, Maximum and Calculations   | 21–23    |

## Important Techniques to Learn

| Technique             | Relevant Problems          |
|-----------------------|----------------------------|
| Basic Array Traversal | 1, 5, 6, 8, 12, 21, 22, 23 |
| Linear Search         | 7, 10, 13                  |
| Nested Loops          | 8, 9                       |
| Two Pointers          | 15, 19                     |
| Array Copying         | 4, 14                      |
| In-place Modification | 16, 17, 18, 19, 20         |
| Mathematical Formula  | 11                         |
| Frequency Counting    | 8                          |

