<!--
number: 0188
title: Best Time to Buy and Sell Stock IV
pattern: dp-2d
difficulty: Hard
languages: Java
slug: best-time-to-buy-and-sell-stock-iv
last_reviewed: 2026-12-04
-->
# Best Time to Buy and Sell Stock IV
[Problem Description](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/description/)

Summary: Given an integer `k` and an array `prices` where `prices[i]` is a stock's price on day `i`, return the maximum profit achievable with at most `k` transactions. At most one share may be held at a time.

## Algorithm
State-machine DP over a chain of `2k` states, generalizing [123](../0123-best-time-to-buy-and-sell-stock-iii/).

The four variables in 123 follow one repeating pattern. Indexing them as arrays exposes it:
- `buy[t]`: the best balance while holding the `t`-th share.
- `sell[t]`: the best balance after completing the `t`-th transaction.
- `sell[0] = 0`: the base state, with no transactions and no profit. It makes the first purchase use the same formula as every other.

1. **Initialization:** allocate both arrays with size `k + 1`. Fill `buy` with `Integer.MIN_VALUE`, since holding is impossible before a purchase. `sell` defaults to 0.
2. **Each day with price `p`:** walk the chain `buy[1] → sell[1] → buy[2] → ... → sell[k]`. For each `t` from 1 to `k`, each state either stays as it was or advances from the previous state:
   - `buy[t]`: buy the `t`-th share using the profit from `t - 1` completed transactions.
   - `sell[t]`: sell the `t`-th share.
3. Return `sell[k]`.

## Recurrence
For each price $p$, and for $t = 1, \ldots, k$ in order:

$$
\begin{aligned}
\text{buy}[t] &= \max\big(\text{buy}[t],\ \text{sell}[t-1] - p\big) \\
\text{sell}[t] &= \max\big(\text{sell}[t],\ \text{buy}[t] + p\big)
\end{aligned}
$$

with $\text{buy}[t] = -\infty$ and $\text{sell}[t] = 0$ initially, and $\text{sell}[0] = 0$ throughout. The answer is $\text{sell}[k]$.

## Complexity

| Time | Space |
|---|---|
| $O(nk)$ | $O(k)$ |

## Notes
- **Relation to 123:** with `k = 2`, this is exactly the four-variable solution. The base entry `sell[0] = 0` is what turns 123's special-case `-p` into the general `sell[t - 1] - p`.
- **Fewer transactions are covered:** skipping a transition is always allowed, so `sell[k]` is at least the best result with any smaller number of transactions.
- **Same-day updates are harmless:** a state that uses one updated earlier on the same day amounts to buying and selling on the same day for zero gain, which never beats an existing option.
- **Large `k` optimization:** each transaction needs at least two days, so at most `n / 2` can be completed. When `k >= n / 2`, the cap never binds, and the answer is the greedy sum of every positive daily change from 122.
