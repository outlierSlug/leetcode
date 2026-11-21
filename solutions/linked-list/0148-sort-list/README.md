<!--
number: 0148
title: Sort List
pattern: linked-list
difficulty: Medium
languages: Java
slug: sort-list
last_reviewed: 2026-11-20
-->
# Sort List
[Problem Description](https://leetcode.com/problems/sort-list/description/)

Summary: Given the `head` of a linked list, return the list sorted in ascending order.

## Algorithm
Recursive mergesort: split the list at its middle, sort each half, and merge.

Mergesort suits linked lists because it needs only sequential access and splicing. Quicksort and heapsort depend on fast random access, which a linked list does not provide.

1. **Base case:** an empty list or a single node is already sorted, so return `head`.
2. **Find the left middle:** start `slow = head` and `fast = head.next`, then advance `slow` by one and `fast` by two while `fast` and `fast.next` are non-null. Starting `fast` one node ahead makes `slow` stop at the **end of the left half**, so a two-node list splits into one node on each side.
3. **Cut:** save `mid = slow.next`, then set `slow.next = null` to terminate the left half.
4. **Conquer:** recursively sort the left half (from `head`) and the right half (from `mid`).
5. **Combine:** merge the two sorted halves with the two-list merge from 21.

## Complexity

| Time | Space |
|---|---|
| $O(n \log n)$ | $O(\log n)$ |

The recursion satisfies $T(n) = 2T(n/2) + O(n)$: there are $\log n$ levels, and each level does $O(n)$ total work across its splits and merges. The merges relink existing nodes, so the only auxiliary space is the recursion stack.

## Notes
- [Video Solution](https://www.youtube.com/watch?v=kRs64RYa0V8)
