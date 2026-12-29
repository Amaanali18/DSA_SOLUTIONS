# Minimum Elements to Add to Form a Given Sum

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **URL** | [https://leetcode.com/problems/minimum-elements-to-add-to-form-a-given-sum/submissions/2227372804/](https://leetcode.com/problems/minimum-elements-to-add-to-form-a-given-sum/submissions/2227372804/) |
| **Problem ID** | minimum-elements-to-add-to-form-a-given-sum |
| **Language** | Java |
| **Runtime** | 1 ms |
| **Memory** | 87372000 MB |
| **Accepted At** | 2026-12-29T11:52:07.000Z |

## Tags

`Array`, `Greedy`

## Problem Statement

You are given an integer array `nums` and two integers `limit` and `goal`. The array `nums` has an interesting property that `abs(nums[i]) &lt;= limit`.

Return *the minimum number of elements you need to add to make the sum of the array equal to *`goal`. The array must maintain its property that `abs(nums[i]) &lt;= limit`.

Note that `abs(x)` equals `x` if `x &gt;= 0`, and `-x` otherwise.

&nbsp;

Example 1:**

```

**Input:** nums = [1,-1,1], limit = 3, goal = -4
**Output:** 2
**Explanation:** You can add -2 and -3, then the sum of the array will be 1 - 1 + 1 - 2 - 3 = -4.

```

Example 2:**

```

**Input:** nums = [1,-10,9,1], limit = 100, goal = 0
**Output:** 1

```

&nbsp;

**Constraints:**

	- `1 &lt;= nums.length &lt;= 105`

	- `1 &lt;= limit &lt;= 106`

	- `-limit &lt;= nums[i] &lt;= limit`

	- `-109 &lt;= goal &lt;= 109`

---
