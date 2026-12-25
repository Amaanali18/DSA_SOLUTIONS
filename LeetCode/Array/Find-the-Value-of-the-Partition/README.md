# Find the Value of the Partition

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **URL** | [https://leetcode.com/problems/find-the-value-of-the-partition/submissions/2224622681/](https://leetcode.com/problems/find-the-value-of-the-partition/submissions/2224622681/) |
| **Problem ID** | find-the-value-of-the-partition |
| **Language** | Java |
| **Runtime** | 22 ms |
| **Memory** | 64140000 MB |
| **Accepted At** | 2026-12-25T14:50:21.000Z |

## Tags

`Array`, `Sorting`

## Problem Statement

You are given a **positive** integer array `nums`.

Partition `nums` into two arrays,&nbsp;`nums1` and `nums2`, such that:

	- Each element of the array `nums` belongs to either the array `nums1` or the array `nums2`.

	- Both arrays are **non-empty**.

	- The value of the partition is **minimized**.

The value of the partition is `|max(nums1) - min(nums2)|`.

Here, `max(nums1)` denotes the maximum element of the array `nums1`, and `min(nums2)` denotes the minimum element of the array `nums2`.

Return *the integer denoting the value of such partition*.

&nbsp;

Example 1:**

```

**Input:** nums = [1,3,2,4]
**Output:** 1
**Explanation:** We can partition the array nums into nums1 = [1,2] and nums2 = [3,4].
- The maximum element of the array nums1 is equal to 2.
- The minimum element of the array nums2 is equal to 3.
The value of the partition is |2 - 3| = 1. 
It can be proven that 1 is the minimum value out of all partitions.

```

Example 2:**

```

**Input:** nums = [100,1,10]
**Output:** 9
**Explanation:** We can partition the array nums into nums1 = [10] and nums2 = [100,1].
- The maximum element of the array nums1 is equal to 10.
- The minimum element of the array nums2 is equal to 1.
The value of the partition is |10 - 1| = 9.
It can be proven that 9 is the minimum value out of all partitions.

```

&nbsp;

**Constraints:**

	- `2 &lt;= nums.length &lt;= 105`

	- `1 &lt;= nums[i] &lt;= 109`

---
