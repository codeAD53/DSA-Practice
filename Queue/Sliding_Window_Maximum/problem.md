# Sliding Window Maximum

## Problem: 

Given an integer array and window size k, return the maximum element from every sliding window.

Example:

Input:

nums = [1,3,-1,-3,5,3,6,7]

k = 3

Output:

[3,3,5,5,6,7]

[1, 3, -1]       → 3

[3, -1, -3]      → 3

[-1, -3, 5]      → 5

[-3, 5, 3]       → 5

[5, 3, 6]        → 6

[3, 6, 7]        → 7

**Approach:** 

Monotonic Deque:

A deque is a double-ended queue.

We maintain indices in decreasing order of their corresponding values.

Three important operations:
1. Remove indices that are outside the current window from the front.
2. Remove smaller elements from the back because they cannot be maximum while a newer, larger element exists.
3. The front of the deque always contains the maximum element's index.