# Traffic Signal Color

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **URL** | [https://leetcode.com/problems/traffic-signal-color/submissions/2225993543/?envType=daily-question&envId=2026-12-27](https://leetcode.com/problems/traffic-signal-color/submissions/2225993543/?envType=daily-question&envId=2026-12-27) |
| **Problem ID** | traffic-signal-color |
| **Language** | Java |
| **Runtime** | 1 ms |
| **Memory** | 43132000 MB |
| **Accepted At** | 2026-12-27T14:36:31.000Z |

## Tags

`Math`, `String`, `Simulation`

## Problem Statement

You are given an integer `timer` representing the remaining time (in seconds) on a traffic signal.

The signal follows these rules:

	- If `timer == 0`, the signal is `&quot;Green&quot;`

	- If `timer == 30`, the signal is `&quot;Orange&quot;`

	- If `30 &lt; timer &lt;= 90`, the signal is `&quot;Red&quot;`

Return the current state of the signal. If none of the above conditions are met, return `&quot;Invalid&quot;`.

&nbsp;

Example 1:**

**Input:** timer = 60

**Output:** &quot;Red&quot;

**Explanation:**

Since `timer = 60`, and `30 &lt; timer &lt;= 90`, the answer is `&quot;Red&quot;`.

Example 2:**

**Input:** timer = 5

**Output:** &quot;Invalid&quot;

**Explanation:**

Since `timer = 5`, it does not satisfy any of the given conditions, the answer is `&quot;Invalid&quot;`.

&nbsp;

**Constraints:**

	- `0 &lt;= timer &lt;= 1000`

---
