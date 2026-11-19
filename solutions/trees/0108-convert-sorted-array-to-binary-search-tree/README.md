<!--
number: 0108
title: Convert Sorted Array to Binary Search Tree
pattern: trees
difficulty: Easy
languages: Java
slug: convert-sorted-array-to-binary-search-tree
last_reviewed: 2026-11-18
-->
# Convert Sorted Array to Binary Search Tree
[Problem Description](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/description/)

Summary: Given an integer array `nums` sorted in ascending order, convert it to a height-balanced binary search tree, where the depths of the two subtrees of every node differ by at most 1.

## Algorithm
Divide and conquer over index ranges, choosing the middle element as each root.

A recursive helper `build(nums, lo, hi)` builds a balanced BST from `nums[lo..hi]` and returns its root:
- **Base case:** if `hi < lo`, the range is empty, so return `null`.
- **Divide:** compute `mid = lo + (hi - lo) / 2` and create the root from `nums[mid]`.
- **Conquer:** build the left subtree from `[lo, mid - 1]` and the right subtree from `[mid + 1, hi]`.
- **Combine:** attach both subtrees to the root and return it.

The main function calls `build(nums, 0, nums.length - 1)`.

**Why the middle gives a valid, balanced BST:**
- **BST property:** the array is sorted, so every element left of `mid` is smaller than the root and every element right of it is larger.
- **Balance:** removing the root from a range of `k` elements leaves halves of sizes $\lfloor (k-1)/2 \rfloor$ and $\lceil (k-1)/2 \rceil$, which differ by at most 1. Subtree height depends only on size and is non-decreasing in it, so sibling heights also differ by at most 1. The same argument applies at every node.

## Complexity

| Time | Space |
|---|---|
| $O(n)$ | $O(\log n)$ |

Each element becomes exactly one node with $O(1)$ work. The recursion depth equals the height of the balanced tree, $O(\log n)$. The output tree's $O(n)$ nodes are required by the problem and not counted as auxiliary space.

## Notes

