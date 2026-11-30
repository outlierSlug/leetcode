<!--
number: 0213
title: House Robber II
pattern: dp-1d
difficulty: Medium
languages: Java
slug: house-robber-ii
last_reviewed: 2026-11-30
-->
# House Robber II
[Problem Description](https://leetcode.com/problems/house-robber-ii/description/)

Summary: Houses are arranged in a circle, and `nums[i]` is the amount of money in house `i`. Adjacent houses cannot both be robbed, and the first and last houses are adjacent. Return the maximum amount that can be robbed.

## Algorithm
Reduce the circle to two linear House Robber problems.

Because the first and last houses are adjacent, no valid plan robs both. Every plan therefore either skips the last house or skips the first house:
- **Exclude the last house:** solve House Robber I on houses `[0, n - 2]`.
- **Exclude the first house:** solve House Robber I on houses `[1, n - 1]`.

The answer is the larger of the two. A single house is a special case, since excluding either end leaves nothing, so it returns `nums[0]` directly.

Each linear subproblem uses the House Robber I DP: at each house, either skip it and keep the best total so far, or rob it and add its value to the best total from two houses back.

## Recurrence
For a linear range of houses, let $dp[i]$ be the maximum loot from the houses up to $i$:

$$
dp[i] = \max\big(dp[i-1],\ dp[i-2] + \text{nums}[i]\big)
$$

with $dp[0] = \text{nums}[0]$ and $dp[1] = \max(\text{nums}[0], \text{nums}[1])$. The final answer is

$$
\max\big(\text{rob}(0,\ n-2),\ \text{rob}(1,\ n-1)\big)
$$

## Complexity

| Approach | Time | Space |
|---|---|---|
| Array copies + DP array | $O(n)$ | $O(n)$ |
| Index ranges + rolling variables | $O(n)$ | $O(1)$ |

## Notes
- **Why two cases suffice:** a plan that robs neither end is valid in both subproblems, so it is still covered.
- **Avoiding copies:** passing `lo` and `hi` indices to the helper removes the $O(n)$ cost of `Arrays.copyOfRange`.
- **Rolling variables:** each state reads only the previous two, so two variables (`prev1`, `prev2`), both starting at 0, replace the array and remove the need for small-length special cases.
- **Related:** 198 (House Robber) is the linear building block. 337 (House Robber III) moves the problem onto a binary tree, where each node returns a pair: the best loot with and without robbing that node.
