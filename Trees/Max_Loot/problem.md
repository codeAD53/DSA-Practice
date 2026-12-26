# Maximum Loot on a Tree

## Problem: 

Each node contains some money. Find the maximum money you can collect without selecting both a parent and its direct child.

**Approach:** Tree DP

For every node, calculate two values:

- take: Maximum money if we rob this node.

- skip: Maximum money if we do not rob this node.

The relationships are:

take = node.val + left.skip + right.skip

skip = max(left.take, left.skip) + max(right.take, right.skip)
