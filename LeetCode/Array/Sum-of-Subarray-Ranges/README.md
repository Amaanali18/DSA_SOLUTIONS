# Sum of Subarray Ranges

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **URL** | [https://leetcode.com/problems/sum-of-subarray-ranges/submissions/2221107547/?envType=daily-question&envId=2026-12-20](https://leetcode.com/problems/sum-of-subarray-ranges/submissions/2221107547/?envType=daily-question&envId=2026-12-20) |
| **Problem ID** | sum-of-subarray-ranges |
| **Language** | Java |
| **Runtime** | 16 ms |
| **Memory** | 45816000 MB |
| **Accepted At** | 2026-12-20T09:57:57.000Z |

## Tags

`Array`, `Stack`, `Monotonic Stack`

## Problem Statement

You are given an integer array `nums`. The **range** of a subarray of `nums` is the difference between the largest and smallest element in the subarray.

Return *the **sum of all** subarray ranges of *`nums`*.*

A subarray is a contiguous **non-empty** sequence of elements within an array.

&nbsp;

Example 1:**

```

**Input:** nums = [1,2,3]
**Output:** 4
**Explanation:** The 6 subarrays of nums are the following:
[1], range = largest - smallest = 1 - 1 = 0 
[2], range = 2 - 2 = 0
[3], range = 3 - 3 = 0
[1,2], range = 2 - 1 = 1
[2,3], range = 3 - 2 = 1
[1,2,3], range = 3 - 1 = 2
So the sum of all ranges is 0 + 0 + 0 + 1 + 1 + 2 = 4.
```

Example 2:**

```

**Input:** nums = [1,3,3]
**Output:** 4
**Explanation:** The 6 subarrays of nums are the following:
[1], range = largest - smallest = 1 - 1 = 0
[3], range = 3 - 3 = 0
[3], range = 3 - 3 = 0
[1,3], range = 3 - 1 = 2
[3,3], range = 3 - 3 = 0
[1,3,3], range = 3 - 1 = 2
So the sum of all ranges is 0 + 0 + 0 + 2 + 0 + 2 = 4.

```

Example 3:**

```

**Input:** nums = [4,-2,-3,4,1]
**Output:** 59
**Explanation:** The sum of all subarray ranges of nums is 59.

```

&nbsp;

**Constraints:**

	- `1 &lt;= nums.length &lt;= 1000`

	- `-109 &lt;= nums[i] &lt;= 109`

&nbsp;

**Follow-up:** Could you find a solution with `O(n)` time complexity?

## Constraints

- 1 &lt;= nums.length &lt;= 1000
- -109 &lt;= nums[i] &lt;= 109

---
