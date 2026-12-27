# Minimum Insertions to Form a Palindrome


## Problem: 

Given a string, find the minimum number of characters you need to insert to make it a palindrome.

A palindrome reads the same forward and backward.

Ex:

Input:  mbadm
Output: 2

Input:  leetcode
Output: 5

Input:  race
Output: 3

**Approach:**

Dynamic Programming (Interval DP)
We use a 2D DP array:

dp[i][j] = Minimum insertions required to make substring s[i...j] a palindrome.

There are two cases.

Case 1: Characters match

If:

s[i] = s[j]

Then:

dp[i][j] = dp[i+1][j-1]


Case 2: Characters don't match

We have two choices:
- Insert a character matching the left character.
- Insert a character matching the right character.
Take the minimum:

dp[i][j] = 1 + min(dp[ i + 1 ][ j ],dp[ i ][ j - 1])
