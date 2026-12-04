# First Matching Character From Both Ends

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **URL** | [https://leetcode.com/problems/first-matching-character-from-both-ends/submissions/2209002527/?envType=daily-question&envId=2026-12-04](https://leetcode.com/problems/first-matching-character-from-both-ends/submissions/2209002527/?envType=daily-question&envId=2026-12-04) |
| **Problem ID** | first-matching-character-from-both-ends |
| **Language** | Java |
| **Runtime** | 1 ms |
| **Memory** | 43160000 MB |
| **Accepted At** | 2026-12-04T02:59:38.000Z |

## Tags

`Two Pointers`, `String`

## Problem Statement

You are given a string `s` of length `n` consisting of lowercase English letters.

Return the smallest index `i` such that `s[i] == s[n - i - 1]`.

If no such index exists, return -1.

&nbsp;

Example 1:**

**Input:** s = &quot;abcacbd&quot;

**Output:** 1

**Explanation:**

At index `i = 1`, `s[1]` and `s[5]` are both `&#39;b&#39;`.

No smaller index satisfies the condition, so the answer is 1.

Example 2:**

**Input:** s = &quot;abc&quot;

**Output:** 1

**Explanation:**

​​​​​​​At index `i = 1`, the two compared positions coincide, so both characters are `&#39;b&#39;`.

No smaller index satisfies the condition, so the answer is 1.

Example 3:**

**Input:** s = &quot;abcdab&quot;

**Output:** -1

**Explanation:**

​​​​​​​For every index `i`, the characters at positions `i` and `n - i - 1` are different.

Therefore, no valid index exists, so the answer is -1.

&nbsp;

**Constraints:**

	- `1 &lt;= n == s.length &lt;= 100`

	- `s` consists of lowercase English letters.

---
