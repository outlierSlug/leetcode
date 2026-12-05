<!--
number: 0123
title: Best Time to Buy and Sell Stock III
pattern: dp-2d
difficulty: Hard
languages: Java
slug: best-time-to-buy-and-sell-stock-iii
last_reviewed: 2026-12-04
-->
# Best Time to Buy and Sell Stock III
[Problem Description](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/description/)

Summary: Given an array `prices` where `prices[i]` is a stock's price on day `i`, return the maximum profit achievable with at most two transactions. At most one share may be held at a time, so a share must be sold before buying again.

## Algorithm
State-machine DP with four rolling variables.

With a cap on transactions, the greedy approach from 122 no longer works, so the number of completed transactions becomes part of the state. Since only one share can be held at a time, the states form a chain: buy the 1st share, sell it, buy the 2nd, sell it. Each variable holds the best cash balance achievable while ending the current day in that state:

| State | Meaning |
|---|---|
| `buy1` | holding the 1st share |
| `sell1` | completed the 1st transaction |
| `buy2` | holding the 2nd share |
| `sell2` | completed the 2nd transaction |

1. **Initialization:** the holding states start at `Integer.MIN_VALUE`, meaning not yet possible. The sold states start at 0.
2. **Each day with price `p`:** every state either stays as it was (do nothing) or advances from the previous state by one action, keeping the better of the two:
   - `buy1`: buy starting from 0 profit.
   - `sell1`: sell the 1st share.
   - `buy2`: buy the 2nd share, funded by the profit in `sell1`.
   - `sell2`: sell the 2nd share.
3. Return `sell2`.

## Recurrence
For each price $p$, in order:

$$
\begin{aligned}
\text{buy}_1 &= \max(\text{buy}_1,\ -p) \\
\text{sell}_1 &= \max(\text{sell}_1,\ \text{buy}_1 + p) \\
\text{buy}_2 &= \max(\text{buy}_2,\ \text{sell}_1 - p) \\
\text{sell}_2 &= \max(\text{sell}_2,\ \text{buy}_2 + p)
\end{aligned}
$$

with $\text{buy}_1 = \text{buy}_2 = -\infty$ and $\text{sell}_1 = \text{sell}_2 = 0$ initially. The answer is $\text{sell}_2$.

## Complexity

| Time | Space |
|---|---|
| $O(n)$ | $O(1)$ |

## Notes
- **Fewer transactions are covered:** skipping a transition is always allowed, so $\text{sell}_2 \ge \text{sell}_1 \ge 0$. A plan with one transaction or none is never lost.
- **Same-day updates are harmless:** updating all four states in sequence lets a state use one updated earlier on the same day, which amounts to buying and selling on the same day for zero gain. That never beats an existing option.