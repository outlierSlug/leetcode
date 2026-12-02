<!--
number: 0064
title: Minimum Path Sum
pattern: dp-2d
difficulty: Medium
languages: Java
slug: minimum-path-sum
last_reviewed: 2026-12-02
-->
# Minimum Path Sum
[Problem Description](https://leetcode.com/problems/minimum-path-sum/description/)

Summary: Given an `m × n` grid of non-negative integers, find a path from the top-left corner to the bottom-right corner that minimizes the sum of all numbers along it. At each step, the path may move only right or down.

## Algorithm
Bottom-up 2D DP with a sentinel row and column.

Let `dp[i][j]` be the minimum path sum from `(i, j)` to the bottom-right corner. Each cell's cost is its own value plus the cheaper of its two moves: down to `(i + 1, j)` or right to `(i, j + 1)`.

1. **Table:** allocate `dp` with size `(m + 1) × (n + 1)`. Fill the extra bottom row and right column with `Integer.MAX_VALUE`, except `dp[m][n - 1] = 0`, which sits directly below the destination.
2. **Fill order:** each cell depends on the cell below and the cell to its right, so fill rows from `m - 1` up to 0, sweeping each row from `n - 1` down to 0.
3. **Each cell:** `grid[i][j]` plus the minimum of the cell below and the cell to the right.
4. Return `dp[0][0]`.

**Why the padding works:** at the destination, the minimum is `min(0, MAX) = 0`, so its value is just `grid[m - 1][n - 1]`. On the last row and column, the padding side is `MAX`, so the minimum always picks the one real neighbor. Every real cell has at least one real neighbor, so `MAX` is never added to anything and cannot overflow.

## Recurrence

$$
dp[m][n-1] = 0, \qquad dp[m][j] = dp[i][n] = \infty \ \text{otherwise}
$$

$$
dp[i][j] = \text{grid}[i][j] + \min\big(dp[i+1][j],\ dp[i][j+1]\big)
$$

The answer is $dp[0][0]$.

## Complexity

| Approach | Time | Space |
|---|---|---|
| 2D table | $O(mn)$ | $O(mn)$ |
| 1D rolling array | $O(mn)$ | $O(n)$ |

## Notes
- **Space optimization ($O(n)$):** a single array of length `n + 1`, initialized to `MAX` with `dp[n - 1] = 0`, represents the sentinel row. The extra slot `dp[n]` stays `MAX` as the permanent right edge. Sweeping each row right to left, `dp[j] = grid[i][j] + min(dp[j], dp[j + 1])` is correct in place: `dp[j]` still holds the row below, and `dp[j + 1]` has already been updated to the current row, which is exactly the "right" value needed.
```java
class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[n - 1] = 0;
        
        // Bottom-up tabulation, right to left
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                // dp[j] = below, dp[j + 1] = right
                dp[j] = grid[i][j] + Math.min(dp[j], dp[j + 1]);
            }
        }

        // The min path sum starts at the top-left cell
        return dp[0];
    }
}

```
