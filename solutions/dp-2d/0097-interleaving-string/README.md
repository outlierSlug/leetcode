<!--
number: 0097
title: Interleaving String
pattern: dp-2d
difficulty: Medium
languages: Java
slug: interleaving-string
last_reviewed: 2026-12-02
-->
# Interleaving String
[Problem Description](https://leetcode.com/problems/interleaving-string/description/)

Summary: Given strings `s1`, `s2`, and `s3`, return whether `s3` is formed by an interleaving of `s1` and `s2`: a merge of their characters that preserves the order within each string.

## Algorithm
2D DP over prefixes of `s1` and `s2`.

**Deriving the state:** build `s3` one character at a time. At each step, the next character must come from the front of the remaining part of `s1` or of `s2`. The only information that matters is how many characters of each have been used, `i` and `j`. The position in `s3` is then determined as `i + j`, so no third index is needed. Different choice sequences reach the same `(i, j)`, so caching each state turns an exponential recursion into a table of `(m + 1) × (n + 1)` booleans.

Let `dp[i][j]` be whether `s1[0..i)` and `s2[0..j)` can interleave to form `s3[0..i+j)`.

1. **Length check:** if `m + n != s3.length()`, return `false`.
2. **Base case:** `dp[0][0] = true`, since two empty prefixes form an empty prefix. Row 0 and column 0 are real states (nothing used from `s1`, or nothing from `s2`), computed by the same transition with one option unavailable.
3. **Fill order:** each cell depends on the cell above and the cell to the left, so fill top to bottom, left to right.
4. **Each cell:** with `k = i + j - 1` as the position of the newly matched character in `s3`:
   - **From above** (the new character came from `s1`): `dp[i - 1][j]` holds and `s1[i - 1] == s3[k]`.
   - **From the left** (it came from `s2`): `dp[i][j - 1]` holds and `s2[j - 1] == s3[k]`.
   - `dp[i][j]` is true if either holds.
5. Return `dp[m][n]`.

**Grid view:** with `s1` down the rows and `s2` across the columns, moving down takes the next character of `s1` and moving right takes the next character of `s2`. A move is allowed only if that character matches the next character of `s3`. The problem asks whether a path exists from `(0, 0)` to `(m, n)`, like 63 (Unique Paths II) with booleans instead of counts.

## Recurrence

$$
dp[0][0] = \text{true}
$$

$$
dp[i][j] = \big(dp[i-1][j] \land s_1[i-1] = s_3[i+j-1]\big) \lor \big(dp[i][j-1] \land s_2[j-1] = s_3[i+j-1]\big)
$$

where each term applies only when its index is positive. The answer is $dp[m][n]$.

## Complexity
Let `m` and `n` be the lengths of `s1` and `s2`.

| Approach | Time | Space |
|---|---|---|
| 2D table | $O(mn)$ | $O(mn)$ |
| 1D rolling array | $O(mn)$ | $O(n)$ |

## Notes
- **Why greedy fails:** when the next character of `s3` matches the fronts of both `s1` and `s2`, choosing one can strand the match later. The DP keeps both possibilities.
- **Combine with OR, never overwrite:** assigning the from-left result after the from-above result replaces it, so a cell reachable only from above becomes `false`. Computing both cases and taking their `||` avoids this.
- **Indexing:** `dp` indices are prefix lengths (counts), while string indices are positions. The newest character of a length-`i` prefix is at position `i - 1`, and the newest matched character of `s3` is at `i + j - 1`.
- **Guards:** `i > 0` and `j > 0` short-circuit before any lookup, keeping row 0 and column 0 in bounds.
- **Space optimization ($O(n)$):** in a single array swept left to right, `dp[j]` still holds the row above and `dp[j - 1]` already holds the current row, which are exactly the two dependencies. No saved variable is needed, as in 64 and 63.