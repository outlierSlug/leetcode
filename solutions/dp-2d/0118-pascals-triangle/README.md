<!--
number: 0118
title: Pascal's Triangle
pattern: dp-2d
difficulty: Easy
languages: Java
slug: pascals-triangle
last_reviewed: 2026-11-30
-->
# Pascal's Triangle
[Problem Description](https://leetcode.com/problems/pascals-triangle/description/)

Summary: Given an integer `numRows`, return the first `numRows` rows of Pascal's triangle, where each number is the sum of the two numbers directly above it.

## Algorithm
Build the triangle row by row, computing each row from the previous one.

Left-aligned, the triangle is a jagged 2D array where row `i` has `i + 1` entries:

    1
    1 1
    1 2 1
    1 3 3 1

In this view, the two parents of position `(i, j)` are directly above, `(i - 1, j)`, and up-left, `(i - 1, j - 1)`.

For each row `i` from 0 to `numRows - 1`:
- **Edges:** positions `j = 0` and `j = i` are always 1. For row 0, both conditions hold on the same entry.
- **Interior:** for `1 <= j <= i - 1`, the value is `prev[j - 1] + prev[j]`, where `prev` is row `i - 1`.

Append each completed row to the result.

## Recurrence

$$
T[i][0] = T[i][i] = 1
$$

$$
T[i][j] = T[i-1][j-1] + T[i-1][j], \qquad 1 \le j \le i - 1
$$

## Complexity
Let `n` be `numRows`.

| Time | Space |
|---|---|
| $O(n^2)$ | $O(n^2)$ |

The triangle has $\frac{n(n+1)}{2}$ entries, each computed in $O(1)$. The output itself is $O(n^2)$, so no solution can do better.

## Notes
- **Previous-row lookups are safe:** interior entries exist only when `i >= 2`, so row 0 never reads a previous row.
- **Binomial coefficients:** entry `(i, j)` equals $\binom{i}{j}$, so a single row can be computed directly using $\binom{i}{j} = \binom{i}{j-1} \cdot \frac{i - j + 1}{j}$.
