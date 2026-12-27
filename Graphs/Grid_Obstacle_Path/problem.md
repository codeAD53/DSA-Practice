# Shortest Path in Grid with Obstacle Elimination


## Problem: 
Given a grid containing:

- 0 = Empty cell

- 1 = Obstacle

You can eliminate at most k obstacles. Find the shortest path from the top-left corner to the bottom-right corner.

**Approach:** BFS (Breadth-First Search)

Normal BFS tracks the current position (row, col).

Here, we need one additional piece of information: how many obstacles we can still eliminate.

Our BFS state is:

(row, col, remainingK)

Steps:
1. Start from (0, 0, k).
2. Explore four directions: up, down, left, right.
3. If the next cell is an obstacle, decrease remaining k by 1.
4. If remaining k becomes negative, skip that cell.
5. Use BFS to find the shortest path.

The important difference from normal BFS
In normal BFS, we track whether a cell has been visited.

But here, simply tracking a cell is not enough.

Imagine reaching the same cell in two ways:
- Path A: 5 moves, 0 obstacles eliminated.
- Path B: 4 moves, 1 obstacle eliminated.
These are different states because the remaining obstacle eliminations are different