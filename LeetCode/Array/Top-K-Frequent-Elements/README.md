# Top K Frequent Elements

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **URL** | [https://leetcode.com/problems/top-k-frequent-elements/submissions/2227360836/](https://leetcode.com/problems/top-k-frequent-elements/submissions/2227360836/) |
| **Problem ID** | top-k-frequent-elements |
| **Language** | Java |
| **Runtime** | 15 ms |
| **Memory** | 47208000 MB |
| **Accepted At** | 2026-12-29T11:28:17.000Z |

## Tags

`Array`, `Hash Table`, `Divide and Conquer`, `Sorting`, `Heap (Priority Queue)`, `Bucket Sort`, `Counting`, `Quickselect`

## Problem Statement

Given an integer array `nums` and an integer `k`, return *the* `k` *most frequent elements*. You may return the answer in **any order**.

&nbsp;

Example 1:**

**Input:** nums = [1,1,1,2,2,3], k = 2

**Output:** [1,2]

Example 2:**

**Input:** nums = [1], k = 1

**Output:** [1]

Example 3:**

**Input:** nums = [1,2,1,2,1,2,3,1,3,2], k = 2

**Output:** [1,2]

&nbsp;

**Constraints:**

	- `1 &lt;= nums.length &lt;= 105`

	- `-104 &lt;= nums[i] &lt;= 104`

	- `k` is in the range `[1, the number of unique elements in the array]`.

	- It is **guaranteed** that the answer is **unique**.

&nbsp;

**Follow up:** Your algorithm&#39;s time complexity must be better than `O(n log n)`, where n is the array&#39;s size.

## Constraints

- 1 &lt;= nums.length &lt;= 105
- -104 &lt;= nums[i] &lt;= 104
- k is in the range [1, the number of unique elements in the array].

---
