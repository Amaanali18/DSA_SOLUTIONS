# Check If String Is a Prefix of Array

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **URL** | [https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/submissions/2220243003/?envType=daily-question&envId=2026-12-19](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/submissions/2220243003/?envType=daily-question&envId=2026-12-19) |
| **Problem ID** | check-if-string-is-a-prefix-of-array |
| **Language** | Java |
| **Runtime** | 2 ms |
| **Memory** | 43932000 MB |
| **Accepted At** | 2026-12-19T05:59:26.000Z |

## Tags

`Array`, `Two Pointers`, `String`

## Problem Statement

Given a string `s` and an array of strings `words`, determine whether `s` is a **prefix string** of `words`.

A string `s` is a **prefix string** of `words` if `s` can be made by concatenating the first `k` strings in `words` for some **positive** `k` no larger than `words.length`.

Return `true`* if *`s`* is a **prefix string** of *`words`*, or *`false`* otherwise*.

&nbsp;

Example 1:**

```

**Input:** s = &quot;iloveleetcode&quot;, words = [&quot;i&quot;,&quot;love&quot;,&quot;leetcode&quot;,&quot;apples&quot;]
**Output:** true
**Explanation:**
s can be made by concatenating &quot;i&quot;, &quot;love&quot;, and &quot;leetcode&quot; together.

```

Example 2:**

```

**Input:** s = &quot;iloveleetcode&quot;, words = [&quot;apples&quot;,&quot;i&quot;,&quot;love&quot;,&quot;leetcode&quot;]
**Output:** false
**Explanation:**
It is impossible to make s using a prefix of arr.
```

&nbsp;

**Constraints:**

	- `1 &lt;= words.length &lt;= 100`

	- `1 &lt;= words[i].length &lt;= 20`

	- `1 &lt;= s.length &lt;= 1000`

	- `words[i]` and `s` consist of only lowercase English letters.

---
