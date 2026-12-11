# LeetCode-Style Challenges

**Unit 2, Lesson 7** | Uses: nested loops, counting iterations, `Math.sqrt`, casting

## 1. Count Square Sum Triples

**Difficulty: Easy**

A **square triple** is three whole numbers `(a, b, c)` where `a * a + b * b == c * c`. The most famous one is `(3, 4, 5)`, because 9 + 16 = 25. These are the side lengths of right triangles.

Given `n`, return how many square triples there are where `a`, `b` and `c` are all from `1` to `n`. Order matters: `(3, 4, 5)` and `(4, 3, 5)` are **different** triples, so both count.

```java
public static int countTriples(int n)
```

**Example 1:**
```
Input:  n = 5
Output: 2
Explanation: (3, 4, 5) and (4, 3, 5)
```

**Example 2:**
```
Input:  n = 10
Output: 4
Explanation: (3, 4, 5), (4, 3, 5), (6, 8, 10) and (8, 6, 10)
```

**Example 3:**
```
Input:  n = 1
Output: 0
Explanation: 1 * 1 + 1 * 1 is 2, not 1.
```

**Example 4:**
```
Input:  n = 13
Output: 6
Explanation: The 4 from Example 2, plus (5, 12, 13) and (12, 5, 13)
```

**Example 5:**
```
Input:  n = 250
Output: 330
```

**Constraints:**
- `1 <= n <= 250`

**Hints:**
- Try every possible `a`, every possible `b` and every possible `c`. How many loops is that?
- For `n = 250`, how many times does the innermost loop body run? Work it out before you run it. Is that a problem for a computer?

**Follow-up:** Solve it with only **two** nested loops. Once you pick `a` and `b`, there's only one `c` that could work. Use `Math.sqrt` to find it, then check that it really is a whole number and that it isn't bigger than `n`. (This is the perfect square problem from Unit 1 Lesson 3.) How many times does the inner body run now for `n = 250`?
