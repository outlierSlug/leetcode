<!--
number: 0931
title: Minimum Falling Path Sum
pattern: dp-2d
difficulty: Medium
languages: Java
slug: minimum-falling-path-sum
last_reviewed: 2026-12-01
-->
# Minimum Falling Path Sum
[Problem Description](https://leetcode.com/problems/minimum-falling-path-sum/description/)

Summary: Given an `n × n` integer matrix, return the minimum sum of any falling path. A falling path starts at any cell in the first row and moves down one row at a time to the cell directly below, below-left, or below-right.

## Algorithm
Bottom-up 2D DP, the square-grid variant of 120 ([Triangle](../0120-triangle/)).

Let `dp[i][j]` be the minimum falling path sum starting at `(i, j)` and continuing to the bottom.

1. **Table:** allocate `dp` with size `(n + 1) × n`. The extra row `n` is all zeros and serves as the base case.
2. **Fill order:** each row depends only on the row below it, so fill rows from `n - 1` up to 0.
3. **Each cell:** start with the cell directly below, which always exists. If `j > 0`, also consider below-left, and if `j < n - 1`, also consider below-right. The cell's value is `matrix[i][j]` plus the smallest of these options.
4. **Answer:** a path can start at any cell in the top row, so return the minimum over `dp[0]`.

## Recurrence

$$
dp[n][j] = 0
$$

$$
dp[i][j] = \text{matrix}[i][j] + \min_{\substack{k \in \{j-1,\ j,\ j+1\} \\ 0 \le k < n}} dp[i+1][k]
$$

$$
\text{answer} = \min_{0 \le j < n} dp[0][j]
$$

## Complexity

| Approach | Time | Space |
|---|---|---|
| 2D table | $O(n^2)$ | $O(n^2)$ |
| Two rolling arrays | $O(n^2)$ | $O(n)$ |
| One array + saved value | $O(n^2)$ | $O(n)$ |

## Notes
- **Changes from 120 (Triangle):** three options per cell instead of two, edge columns that lack a below-left or below-right neighbor, and no single apex, so the answer is a minimum over the top row rather than one cell.
- **Edge handling without sentinels:** starting from the middle option, which always exists, and adding the diagonals only when in bounds avoids special values. Padding columns would require a sentinel like `Integer.MAX_VALUE` rather than 0, since a 0 would look like a free path.
- **Why the single in-place array from 120 breaks:** sweeping left to right, `dp[j - 1]` has already been overwritten with the current row's value by the time `dp[j]` is computed, so the below-left dependency is lost.
- **Two-array version ($O(n)$ space):** read only from `below` (row `i + 1`) and write only to `curr` (row `i`), then set `below = curr` after each row. Separating reads from writes removes the overwrite problem entirely. After the loop, `below` holds row 0. Swapping two preallocated arrays avoids allocating a new one per row.
- **One array plus a saved value ($O(n)$ space):** before overwriting `dp[j]`, save its old value. That saved value becomes the below-left for `j + 1`. This is the same trick as the `diag` variable in the one-row optimization of 72 (Edit Distance): any dependency to the left of the current cell in a left-to-right sweep must be saved one step early.