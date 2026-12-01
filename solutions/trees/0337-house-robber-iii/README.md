<!--
number: 0337
title: House Robber III
pattern: trees
difficulty: Medium
languages: Java
slug: house-robber-iii
last_reviewed: 2026-11-30
-->
# House Robber III
[Problem Description](https://leetcode.com/problems/house-robber-iii/description/)

Summary: Houses form a binary tree, where each node's value is the money in that house. Two directly linked houses (a parent and its child) cannot both be robbed. Given the `root`, return the maximum amount that can be robbed.

## Algorithm
Postorder tree DP, where each node returns a pair of values.

The choice at each node is the same as in House Robber I and II: rob it or skip it. Adjacency now means parent and child, so a node's best choice depends on both outcomes for its children. The helper `dfs(node)` returns `{rob, skip}`:
- `rob`: the best loot from the node's subtree if the node is robbed.
- `skip`: the best loot from the node's subtree if the node is not robbed.

**Steps:**
1. **Base case:** a `null` node returns `{0, 0}`.
2. **Postorder:** compute the pairs for the left and right children first.
3. **Rob the node:** both children must be skipped, so `rob = node.val + left.skip + right.skip`.
4. **Skip the node:** each child is free, so take its better option independently: `skip = max(left.rob, left.skip) + max(right.rob, right.skip)`.
5. Return `{rob, skip}`. The answer is `max(rob, skip)` at the root.

## Recurrence
For a node $v$ with children $L$ and $R$:

$$
\text{rob}(\text{null}) = \text{skip}(\text{null}) = 0
$$

$$
\text{rob}(v) = v.\text{val} + \text{skip}(L) + \text{skip}(R)
$$

$$
\text{skip}(v) = \max\big(\text{rob}(L), \text{skip}(L)\big) + \max\big(\text{rob}(R), \text{skip}(R)\big)
$$

$$
\text{answer} = \max\big(\text{rob}(\text{root}),\ \text{skip}(\text{root})\big)
$$

## Complexity

| Time | Space |
|---|---|
| $O(n)$ | $O(h)$ |

Each node is visited once with $O(1)$ work. The recursion stack is bounded by the tree height, which is $O(n)$ for a skewed tree.

## Notes
- **Why return a pair:** a naive recursion that compares "rob this node plus its grandchildren" against "skip it and recurse on its children" recomputes the same subtrees and runs in exponential time. Returning both states in one postorder pass computes each node exactly once. Memoizing the naive version with a `HashMap<TreeNode, Integer>` also reaches $O(n)$, but with more overhead.
- **Not just alternating levels:** skipping a node lets each child independently choose its better option, so the optimal plan can skip two consecutive levels.