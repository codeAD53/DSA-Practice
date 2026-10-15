# 3723. Maximize Sum of Squares of Digits

**Difficulty:** Medium

**Topics:** Dynamic Programming, Greedy

**Companies:** Not specified

## Problem

You are given two positive integers `num` and `sum`.

A positive integer `n` is considered **good** if it satisfies both conditions:

- It has exactly `num` digits.
- The sum of its digits is exactly `sum`.

The **score** of a good integer `n` is the sum of the squares of its digits.

Return a string representing the good integer `n` that achieves the maximum score. If multiple integers achieve the same maximum score, return the largest one. If no such integer exists, return an empty string.

## Examples

### Example 1

**Input:** `num = 2, sum = 3`  
**Output:** `"30"`

**Explanation:**

The good integers are `12`, `21`, and `30`.

- Score of `12` = `1^2 + 2^2 = 5`
- Score of `21` = `2^2 + 1^2 = 5`
- Score of `30` = `3^2 + 0^2 = 9`

The maximum score is `9`, achieved by `30`, so the answer is `"30"`.

### Example 2

**Input:** `num = 2, sum = 17`  
**Output:** `"98"`

**Explanation:**

The good integers are `89` and `98`.

- Score of `89` = `8^2 + 9^2 = 145`
- Score of `98` = `9^2 + 8^2 = 145`

The maximum score is `145`, and the largest good integer achieving it is `98`, so the answer is `"98"`.

### Example 3

**Input:** `num = 1, sum = 10`  
**Output:** `""`

**Explanation:**

There is no 1-digit positive integer whose digits sum to `10`, so the answer is an empty string.

## Constraints

- `1 <= num <= 2 * 10^5`
- `1 <= sum <= 2 * 10^6`

## Notes

- The result must be returned as a string.
- If a valid number does not exist, return an empty string.
- When several numbers have the same maximum score, choose the numerically largest one.