<!--
number: 0120
title: Triangle
pattern: dp-2d
difficulty: Medium
languages: Java
slug: triangle
last_reviewed: 2026-12-01
-->
# Triangle
[Problem Description](https://leetcode.com/problems/triangle/description/)

Summary: Given a `triangle` array, return the minimum path sum from top to bottom. From index `j` in a row, a path may move to index `j` or `j + 1` in the next row.

## Algorithm
Bottom-up 2D DP.

A greedy choice of the smaller child at each step does NOT work, as it can lead into an expensive region further down, so each cell needs the best possible cost of everything below it.

Viewing the triangle left-aligned, cell `(i, j)` has two children: `(i + 1, j)` and `(i + 1, j + 1)`. Let `dp[i][j]` be the minimum path sum from `(i, j)` down to the bottom.

1. **Table:** allocate `dp` with size `(n + 1) × (n + 1)`. The extra row `n` is all zeros and serves as the base case, so the last triangle row needs no special handling.
2. **Fill order:** each row depends only on the row below it, so fill rows from `n - 1` up to 0, and within each row, `j` from 0 to `i`.
3. **Each cell:** the cell's own value plus the cheaper of its two children.
4. Return `dp[0][0]`.

Every cell above the base row has exactly two children, so the recurrence never goes out of bounds.

## Recurrence

$$
dp[n][j] = 0
$$

$$
dp[i][j] = \text{triangle}[i][j] + \min\big(dp[i+1][j],\ dp[i+1][j+1]\big)
$$

The answer is $dp[0][0]$.

## Complexity
Let `n` be the number of rows.

| Approach | Time | Space |
|---|---|---|
| 2D table | $O(n^2)$ | $O(n^2)$ |
| 1D rolling array | $O(n^2)$ | $O(n)$ |

## Notes
- **Space optimization ($O(n)$):** each row reads only the row below it, so a single array `dp` of length `n + 1`, starting as all zeros, can hold the row below and be overwritten in place. Updating left to right with `dp[j] = triangle[i][j] + min(dp[j], dp[j + 1])` is safe: when `dp[j]` is overwritten, both `dp[j]` and `dp[j + 1]` still hold the row-below values. The answer is `dp[0]`.