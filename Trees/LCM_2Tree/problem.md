# LCM of 2 Trees

## Problem:

Given two binary trees, construct a new tree where each corresponding node contains the LCM of the values in the two original trees.

**Approach:** Recursion

1. If both nodes are null, return null.
2. If one node is null, return null (assuming corresponding tree structures must match).
3. Calculate LCM of both node values.
4. Recursively construct left and right subtrees.

    Formula:

    LCM(a,b) = |a| *  |b| / GCD(a,b)
    