<!--
number: 0063
title: Unique Paths II
pattern: dp-2d
difficulty: Medium
languages: Java
slug: unique-paths-ii
last_reviewed: 2026-12-02
-->
# Unique Paths II
[Problem Description](https://leetcode.com/problems/unique-paths-ii/description/)

Summary: Given an `m × n` grid where `1` marks an obstacle and `0` an open cell, a robot starts at the top-left corner and moves only right or down. Return the number of unique paths to the bottom-right corner that avoid all obstacles.

## Algorithm
Bottom-up 2D DP that counts paths, with a bottom row and rightmost column of zeroes as padding.

Let `dp[i][j]` be the number of paths from `(i, j)` to the bottom-right corner. Every path from an open cell continues either down or right, and those two sets of paths are disjoint, so the counts add.

1. **Table:** allocate `dp` with size `(m + 1) × (n + 1)`. The default zeros serve as padding, and `dp[m][n - 1] = 1` seeds the destination.
2. **Fill order:** each cell depends on the cell below and the cell to its right, so fill rows from `m - 1` up to 0, sweeping each row from `n - 1` down to 0.
3. **Each cell:** an obstacle has 0 paths. Otherwise, the count is the sum of the counts below and to the right.
4. Return `dp[0][0]`.

**Why the padding works:** 0 never changes a sum, so cells on the last row and column count only their one real neighbor. The single 1 below the destination gives the destination exactly one path.

## Recurrence

$$
dp[m][n-1] = 1, \qquad dp[m][j] = dp[i][n] = 0 \ \text{otherwise}
$$

$$
dp[i][j] =
\begin{cases}
0 & \text{if } \text{grid}[i][j] = 1 \\
dp[i+1][j] + dp[i][j+1] & \text{otherwise}
\end{cases}
$$

The answer is $dp[0][0]$.

## Complexity

| Approach | Time | Space |
|---|---|---|
| 2D table | $O(mn)$ | $O(mn)$ |
| 1D rolling array | $O(mn)$ | $O(n)$ |

## Notes
- **Padding is the identity of the combining operation:** 64 (Minimum Path Sum) pads with `MAX`, which never wins a `min`. This problem pads with 0, which never changes a sum. In both, one padding cell next to the destination seeds its value.
- **Blocked start or destination needs no special case:** a blocked destination is forced to 0, so every count stays 0. A blocked start forces `dp[0][0]` to 0.
- **Space optimization ($O(n)$):** a single array of length `n + 1` with `dp[n - 1] = 1` represents the padding row, and `dp[n]` stays 0 as the right edge. Sweeping right to left, `dp[j] += dp[j + 1]` is correct in place for the same reason as in 64. Setting `dp[j] = 0` for an obstacle is required here, since `dp[j]` otherwise still holds the row below's count.
- **Overflow:** the problem guarantees the answer is at most $2 \times 10^9$, which fits in an `int`.
- **Related:** 62 (Unique Paths) has no obstacles, so its answer is the binomial coefficient $\binom{m+n-2}{m-1}$: choose which of the $m + n - 2$ moves go down, the same counting behind Pascal's triangle in 118. 980 (Unique Paths III) requires visiting every open cell exactly once, which turns it into a backtracking problem.