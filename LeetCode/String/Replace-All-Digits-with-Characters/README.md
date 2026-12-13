# Replace All Digits with Characters

## Problem Information

| Property | Value |
|----------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **URL** | [https://leetcode.com/problems/replace-all-digits-with-characters/submissions/2215919520/?envType=daily-question&envId=2026-12-13](https://leetcode.com/problems/replace-all-digits-with-characters/submissions/2215919520/?envType=daily-question&envId=2026-12-13) |
| **Problem ID** | replace-all-digits-with-characters |
| **Language** | Java |
| **Runtime** | 0 ms |
| **Memory** | 42024000 MB |
| **Accepted At** | 2026-12-13T05:36:45.000Z |

## Tags

`String`

## Problem Statement

You are given a **0-indexed** string `s` that has lowercase English letters in its **even** indices and digits in its **odd** indices.

You must perform an operation `shift(c, x)`, where `c` is a character and `x` is a digit, that returns the `xth` character after `c`.

	- For example, `shift(&#39;a&#39;, 5) = &#39;f&#39;` and `shift(&#39;x&#39;, 0) = &#39;x&#39;`.

For every **odd** index `i`, you want to replace the digit `s[i]` with the result of the `shift(s[i-1], s[i])` operation.

Return `s`* *after replacing all digits. It is **guaranteed** that* *`shift(s[i-1], s[i])`* *will never exceed* *`&#39;z&#39;`.

**Note** that `shift(c, x)` is **not** a preloaded function, but an operation *to be implemented* as part of the solution.

&nbsp;

Example 1:**

```

**Input:** s = &quot;a1c1e1&quot;
**Output:** &quot;abcdef&quot;
**Explanation: **The digits are replaced as follows:
- s[1] -&gt; shift(&#39;a&#39;,1) = &#39;b&#39;
- s[3] -&gt; shift(&#39;c&#39;,1) = &#39;d&#39;
- s[5] -&gt; shift(&#39;e&#39;,1) = &#39;f&#39;
```

Example 2:**

```

**Input:** s = &quot;a1b2c3d4e&quot;
**Output:** &quot;abbdcfdhe&quot;
**Explanation: **The digits are replaced as follows:
- s[1] -&gt; shift(&#39;a&#39;,1) = &#39;b&#39;
- s[3] -&gt; shift(&#39;b&#39;,2) = &#39;d&#39;
- s[5] -&gt; shift(&#39;c&#39;,3) = &#39;f&#39;
- s[7] -&gt; shift(&#39;d&#39;,4) = &#39;h&#39;
```

&nbsp;

**Constraints:**

	- `1 &lt;= s.length &lt;= 100`

	- `s` consists only of lowercase English letters and digits.

	- `shift(s[i-1], s[i]) &lt;= &#39;z&#39;` for all **odd** indices `i`.

## Constraints

- 1 &lt;= s.length &lt;= 100
- s consists only of lowercase English letters and digits.

---
