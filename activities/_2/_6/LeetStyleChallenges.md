# LeetCode-Style Challenges

**Unit 2, Lesson 6** | Uses: loops over Strings, `substring`, `indexOf`, `Math.max`

## 1. Longest Substring Without Repeating Characters

**Difficulty: Medium**

A **substring** is a piece of a String with no gaps: the letters have to be next to each other. In `"pwwkew"`, `"wke"` is a substring, but `"pwke"` is not, because it skips a `w`.

Write a method that finds the longest substring where **no character appears twice**, and returns its **length**.

```java
public static int lengthOfLongestSubstring(String s)
```

Spaces, digits and symbols count as characters too. Uppercase and lowercase are different characters.

**Example 1:**
```
Input:  s = "abcabcbb"
Output: 3
Explanation: "abc" has no repeats. Adding the next letter gives "abca", which repeats a.
             No substring of length 4 works.
```

**Example 2:**
```
Input:  s = "bbbbb"
Output: 1
Explanation: Every substring longer than 1 has two b's. The answer is "b".
```

**Example 3:**
```
Input:  s = "pwwkew"
Output: 3
Explanation: The answer is "wke" (or "kew"). "pwke" has no repeats, but it isn't a substring.
```

**Example 4:**
```
Input:  s = ""
Output: 0
Explanation: The empty String has no characters, so the longest piece has length 0.
```

**Example 5:**
```
Input:  s = " "
Output: 1
Explanation: A space is a character. " " is a substring of length 1 with no repeats.
```

**Example 6:**
```
Input:  s = "dvdf"
Output: 3
Explanation: The answer is "vdf". If you start over from nothing every time you see a repeat,
             you'd throw away the v and only find "df". Don't throw away more than you have to.
```

**Constraints:**
- `0 <= s.length() <= 1000`
- `s` can hold letters, digits, spaces and symbols.

**Hints:**
- Keep a String called `window`: the longest piece with no repeats that **ends at the letter you're on**. Use `window.indexOf(letter)` to check whether the next letter is already in it.
- When the next letter is already in the window, cut off everything up to and including the old copy, then add the new letter: `window = window.substring(window.indexOf(letter) + 1) + letter;` Try it by hand on `"dvdf"`. The window should go `"d"`, `"dv"`, `"vd"`, `"vdf"`.
- Keep the best length so far with `Math.max`.
- Another way: from every starting index, grow a piece one letter at a time until the next letter is already in it. That works too, but it needs a loop inside a loop. Nested loops are next lesson. Can you do it with **one** loop?

**Follow-up:** Write `public static String longestSubstring(String s)` that returns the substring itself instead of its length. `longestSubstring("abcabcbb")` should return `"abc"`. When two substrings tie, like `"wke"` and `"kew"` in `"pwwkew"`, return the one that **starts first**. Which comparison makes that happen: `>` or `>=`? What does yours return for `"abcdeafghij"`?
