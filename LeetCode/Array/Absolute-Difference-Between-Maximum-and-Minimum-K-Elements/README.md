# Absolute Difference Between Maximum and Minimum K Elements

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **URL** | [https://leetcode.com/problems/absolute-difference-between-maximum-and-minimum-k-elements/submissions/2219750898/](https://leetcode.com/problems/absolute-difference-between-maximum-and-minimum-k-elements/submissions/2219750898/) |
| **Problem ID** | absolute-difference-between-maximum-and-minimum-k-elements |
| **Language** | Java |
| **Runtime** | 7 ms |
| **Memory** | 46136000 MB |
| **Accepted At** | 2026-12-18T10:04:28.000Z |

## Tags

`Array`, `Sorting`

## Problem Statement

You are given an integer array `nums` and an integer `k`.

Find the absolute difference between:

	- the **sum** of the `k` **largest** elements in the array; and

	- the **sum** of the `k` **smallest** elements in the array.

Return an integer denoting this difference.

&nbsp;

Example 1:**

**Input:** nums = [5,2,2,4], k = 2

**Output:** 5

**Explanation:**

	- The `k = 2` largest elements are 4 and 5. Their sum is `4 + 5 = 9`.

	- The `k = 2` smallest elements are 2 and 2. Their sum is `2 + 2 = 4`.

	- The absolute difference is `abs(9 - 4) = 5`.

Example 2:**

**Input:** nums = [100], k = 1

**Output:** 0

**Explanation:**

	- The largest element is 100.

	- The smallest element is 100.

	- The absolute difference is `abs(100 - 100) = 0`.

&nbsp;

**Constraints:**

	- `1 &lt;= n == nums.length &lt;= 100`

	- `1 &lt;= nums[i] &lt;= 100`

	- `1 &lt;= k &lt;= n`

---
