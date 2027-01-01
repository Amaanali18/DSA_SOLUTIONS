# First Bad Version

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **URL** | [https://leetcode.com/problems/first-bad-version/submissions/2229352753/?envType=daily-question&envId=2027-01-01](https://leetcode.com/problems/first-bad-version/submissions/2229352753/?envType=daily-question&envId=2027-01-01) |
| **Problem ID** | first-bad-version |
| **Language** | Java |
| **Runtime** | 14 ms |
| **Memory** | 41784000 MB |
| **Accepted At** | 2027-01-01T09:25:24.000Z |

## Tags

`Binary Search`, `Interactive`

## Problem Statement

You are a product manager and currently leading a team to develop a new product. Unfortunately, the latest version of your product fails the quality check. Since each version is developed based on the previous version, all the versions after a bad version are also bad.

Suppose you have `n` versions `[1, 2, ..., n]` and you want to find out the first bad one, which causes all the following ones to be bad.

You are given an API `bool isBadVersion(version)` which returns whether `version` is bad. Implement a function to find the first bad version. You should minimize the number of calls to the API.

&nbsp;

Example 1:**

```

**Input:** n = 5, bad = 4
**Output:** 4
**Explanation:**
call isBadVersion(3) -&gt; false
call isBadVersion(5)&nbsp;-&gt; true
call isBadVersion(4)&nbsp;-&gt; true
Then 4 is the first bad version.

```

Example 2:**

```

**Input:** n = 1, bad = 1
**Output:** 1

```

&nbsp;

**Constraints:**

	- `1 &lt;= bad &lt;= n &lt;= 231 - 1`

---
