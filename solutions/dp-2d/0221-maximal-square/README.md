<!--
number: 0221
title: Maximal Square
pattern: dp-2d
difficulty: Medium
languages: Java
slug: maximal-square
last_reviewed: 2026-12-02
-->
# Maximal Square
[Problem Description](https://leetcode.com/problems/maximal-square/description/)

Summary: Given an `m × n` binary matrix of `'0'` and `'1'` characters, find the largest square containing only `'1'`s and return its area.

## Algorithm
2D DP anchored at each square's bottom-right corner.

A state like "largest square in the subgrid so far" has no clean recurrence. Anchoring the square to a specific cell does: let `dp[i][j]` be the side length of the largest all-`'1'` square whose bottom-right corner is at the corresponding matrix cell.

1. **Table:** allocate `dp` with size `(m + 1) × (n + 1)`. Row 0 and column 0 are zero padding, and `dp[i][j]` corresponds to `matrix[i - 1][j - 1]`.
2. **Fill order:** each cell depends on its up, left, and up-left neighbors, so fill top to bottom, left to right.
3. **Each cell:** a `'0'` cell has side 0. A `'1'` cell has side `1 + min(up, left, up-left)`.
4. **Answer:** track the largest side length during the fill, and return its square.

**Why the minimum of all three neighbors:** the squares ending at the up, left, and up-left neighbors overlap to cover the entire candidate square except the new corner cell. The new square can extend only as far as the smallest of them allows. Using only up and left is wrong:

    0 1
    1 1

Here up and left both have side 1, which would suggest a 2×2 square, but the top-left cell is 0. The up-left neighbor is what guarantees the interior.

## Recurrence

$$
dp[0][j] = dp[i][0] = 0
$$

$$
dp[i][j] =
\begin{cases}
0 & \text{if } \text{matrix}[i-1][j-1] = \text{'0'} \\
1 + \min\big(dp[i-1][j],\ dp[i][j-1],\ dp[i-1][j-1]\big) & \text{otherwise}
\end{cases}
$$

$$
\text{answer} = \Big(\max_{i,j}\ dp[i][j]\Big)^2
$$

## Complexity

| Approach | Time | Space |
|---|---|---|
| 2D table | $O(mn)$ | $O(mn)$ |
| 1D array + saved diagonal | $O(mn)$ | $O(n)$ |

## Notes
- **Padding index shift:** with padding at the top and left, `dp[i][j]` reads `matrix[i - 1][j - 1]`. Indexing the matrix with `[i][j]` instead goes out of bounds on the last row and column.
- **Character comparison:** the matrix holds `char`s, so cells are compared with `'1'`, not the integer `1`.
- **Track the maximum during the fill:** this avoids a second pass. Start it at 0, since an all-`'0'` matrix has no square.
- **Space optimization ($O(n)$):** in a single array swept left to right, left is already the current row's value and up is still the previous row's value, but up-left was overwritten one step earlier. Saving the old `dp[j]` before overwriting it, as with the `diag`.