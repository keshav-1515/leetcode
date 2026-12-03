# LeetCode Practice

Here I practice coding problems and document each solution with an explanation.

## 1. Two Sum

Given an integer array and a target, find the indices of two different elements whose values add up to the target.

### Approach

1. Store every number together with its original index.
2. Sort the number-index pairs by number.
3. Use two pointers: one at the smallest number and one at the largest.
4. If their sum is smaller than the target, move the left pointer forward. If it is larger, move the right pointer backward.
5. When the sum equals the target, return the two original indices.

### Complexity

- Time: `O(n log n)` because the pairs are sorted.
- Space: `O(n)` for the number-index pairs.

Solution: [2 sum.java](./2%20sum.java)
