# Resulting String After Adjacent Removals

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **URL** | [https://leetcode.com/problems/resulting-string-after-adjacent-removals/submissions/2209936210/?envType=daily-question&envId=2026-12-05](https://leetcode.com/problems/resulting-string-after-adjacent-removals/submissions/2209936210/?envType=daily-question&envId=2026-12-05) |
| **Problem ID** | resulting-string-after-adjacent-removals |
| **Language** | Java |
| **Runtime** | 88 ms |
| **Memory** | 47660000 MB |
| **Accepted At** | 2026-12-05T11:15:19.000Z |

## Tags

`String`, `Stack`, `Simulation`

## Problem Statement

You are given a string `s` consisting of lowercase English letters.

You **must** repeatedly perform the following operation while the string `s` has **at least** two **consecutive **characters:

	- Remove the **leftmost** pair of **adjacent** characters in the string that are **consecutive** in the alphabet, in either order (e.g., `&#39;a&#39;` and `&#39;b&#39;`, or `&#39;b&#39;` and `&#39;a&#39;`).

	- Shift the remaining characters to the left to fill the gap.

Return the resulting string after no more operations can be performed.

**Note:** Consider the alphabet as circular, thus `&#39;a&#39;` and `&#39;z&#39;` are consecutive.

&nbsp;

Example 1:**

**Input:** s = &quot;abc&quot;

**Output:** &quot;c&quot;

**Explanation:**

	- Remove `&quot;ab&quot;` from the string, leaving `&quot;c&quot;` as the remaining string.

	- No further operations are possible. Thus, the resulting string after all possible removals is `&quot;c&quot;`.

Example 2:**

**Input:** s = &quot;adcb&quot;

**Output:** &quot;&quot;

**Explanation:**

	- Remove `&quot;dc&quot;` from the string, leaving `&quot;ab&quot;` as the remaining string.

	- Remove `&quot;ab&quot;` from the string, leaving `&quot;&quot;` as the remaining string.

	- No further operations are possible. Thus, the resulting string after all possible removals is `&quot;&quot;`.

Example 3:**

**Input:** s = &quot;zadb&quot;

**Output:** &quot;db&quot;

**Explanation:**

	- Remove `&quot;za&quot;` from the string, leaving `&quot;db&quot;` as the remaining string.

	- No further operations are possible. Thus, the resulting string after all possible removals is `&quot;db&quot;`.

&nbsp;

**Constraints:**

	- `1 &lt;= s.length &lt;= 105`

	- `s` consists only of lowercase English letters.

---
