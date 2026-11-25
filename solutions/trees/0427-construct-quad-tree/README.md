<!--
number: 0427
title: Construct Quad Tree
pattern: trees
difficulty: Medium
languages: Java
slug: construct-quad-tree
last_reviewed: 2026-11-24
-->
# Construct Quad Tree
[Problem Description](https://leetcode.com/problems/construct-quad-tree/description/)

Summary: Given an `n × n` matrix `grid` of 0s and 1s, where `n` is a power of 2, construct its quad tree. A uniform region (all 0s or all 1s) becomes a leaf with that value. Otherwise, the region becomes an internal node whose four children represent its top-left, top-right, bottom-left, and bottom-right quadrants.

## Algorithm
Bottom-up divide and conquer: split down to single cells, then merge uniform quadrants on the way back up.

A recursive helper `build(grid, row, col, size)` returns the quad tree for the `size × size` region with top-left corner `(row, col)`:
1. **Base case:** if `size == 1`, return a leaf with `val = (grid[row][col] == 1)`. A single cell is always uniform.
2. **Divide:** let `half = size / 2`. The quadrants start at `(row, col)`, `(row, col + half)`, `(row + half, col)`, and `(row + half, col + half)`, each with side length `half`.
3. **Conquer:** build all four quadrants recursively.
4. **Combine:**
   - If all four children are leaves **and** share the same `val`, the region is uniform. Discard the children and return a single leaf with that value.
   - Otherwise, return an internal node (`isLeaf = false`) holding the four children. An internal node's `val` may be either value.

The main function calls `build(grid, 0, 0, n)`.

**Why the merge check is correct:** a region is uniform exactly when all four quadrants are uniform and share one value. Each child is returned fully compressed, so "the quadrant is uniform" is equivalent to "the child is a leaf," which makes the check $O(1)$.

## Complexity

| Time | Space |
|---|---|
| $O(n^2)$ | $O(\log n)$ |

Bottom-up makes $n^2 + n^2/4 + n^2/16 + \cdots \approx \frac{4}{3} n^2$ calls with $O(1)$ work each. The recursion depth is $\log_2 n$. The output tree's nodes are required by the problem and not counted as auxiliary space.

## Notes
- **Both merge conditions are required:** four leaves with values `1, 1, 0, 1` are each uniform, but the region is not, so they must remain separate children.
- **Top-down alternative:** scan each region first and return a leaf if it is uniform, otherwise recurse. Each cell is rescanned once per level, which adds a $\log n$ factor. It can still be faster on grids with large uniform regions, since it stops early without recursing.