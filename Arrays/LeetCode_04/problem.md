# 4. Median of Two Sorted Arrays

## Difficulty
Hard

## Topics
- Arrays
- Binary Search

## Problem Statement
You are given two sorted arrays, `nums1` and `nums2`, of sizes `m` and `n` respectively.

Return the median of the two sorted arrays.

The overall run time complexity should be `O(log (m + n))`.

The median is defined as:
- if the total number of elements is odd, the median is the middle element
- if the total number of elements is even, the median is the average of the two middle elements

## Examples

### Example 1
Input: `nums1 = [1,3], nums2 = [2]`

Output: `2.00000`

Explanation: The merged array is `[1,2,3]`, and the median is `2`.

### Example 2
Input: `nums1 = [1,2], nums2 = [3,4]`

Output: `2.50000`

Explanation: The merged array is `[1,2,3,4]`, and the median is `(2 + 3) / 2 = 2.5`.

### Example 3
Input: `nums1 = [1,3], nums2 = [2,4,5]`

Output: `3.00000`

Explanation: The merged array is `[1,2,3,4,5]`, and the median is `3`.

## Constraints
- `nums1.length == m`
- `nums2.length == n`
- `0 <= m <= 1000`
- `0 <= n <= 1000`
- `1 <= m + n <= 2000`
- `-10^6 <= nums1[i], nums2[i] <= 10^6`

## Notes
- Both arrays are already sorted.
- The challenge is to achieve the required logarithmic time complexity without merging both arrays fully.