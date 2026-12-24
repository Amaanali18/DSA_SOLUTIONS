# Array With Elements Not Equal to Average of Neighbors

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **URL** | [https://leetcode.com/problems/array-with-elements-not-equal-to-average-of-neighbors/submissions/2223714932/](https://leetcode.com/problems/array-with-elements-not-equal-to-average-of-neighbors/submissions/2223714932/) |
| **Problem ID** | array-with-elements-not-equal-to-average-of-neighbors |
| **Language** | Java |
| **Runtime** | 47 ms |
| **Memory** | 159872000 MB |
| **Accepted At** | 2026-12-24T05:02:45.000Z |

## Tags

`Array`, `Greedy`, `Sorting`

## Problem Statement

You are given a **0-indexed** array `nums` of **distinct** integers. You want to rearrange the elements in the array such that every element in the rearranged array is **not** equal to the **average** of its neighbors.

More formally, the rearranged array should have the property such that for every `i` in the range `1 &lt;= i &lt; nums.length - 1`, `(nums[i-1] + nums[i+1]) / 2` is **not** equal to `nums[i]`.

Return ***any** rearrangement of *`nums`* that meets the requirements*.

&nbsp;

Example 1:**

```

**Input:** nums = [1,2,3,4,5]
**Output:** [1,2,4,5,3]
**Explanation:**
When i=1, nums[i] = 2, and the average of its neighbors is (1+4) / 2 = 2.5.
When i=2, nums[i] = 4, and the average of its neighbors is (2+5) / 2 = 3.5.
When i=3, nums[i] = 5, and the average of its neighbors is (4+3) / 2 = 3.5.

```

Example 2:**

```

**Input:** nums = [6,2,0,9,7]
**Output:** [9,7,6,2,0]
**Explanation:**
When i=1, nums[i] = 7, and the average of its neighbors is (9+6) / 2 = 7.5.
When i=2, nums[i] = 6, and the average of its neighbors is (7+2) / 2 = 4.5.
When i=3, nums[i] = 2, and the average of its neighbors is (6+0) / 2 = 3.
Note that the original array [6,2,0,9,7] also satisfies the conditions.
```

&nbsp;

**Constraints:**

	- `3 &lt;= nums.length &lt;= 105`

	- `0 &lt;= nums[i] &lt;= 105`

---
