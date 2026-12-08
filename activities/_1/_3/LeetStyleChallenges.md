# LeetCode-Style Challenges

**Unit 1, Lesson 3** | Uses: `Math.sqrt`, `Math.random`, casting, loops

These problems are written like the ones on LeetCode. Each one gives you a **method signature** and asks you to write the body, which is also how the AP exam's free-response questions work.

How to read each problem:
- **Examples** show an input and the exact output your method should return.
- **Constraints** tell you what inputs you'll get. You don't need to handle anything outside them, but you do need to handle everything inside them.
- **Follow-up** is an optional harder version.

There's no auto-grader. Put your methods in one class and call every example from `main`:

```java
System.out.println(isPerfectSquare(16));   // should print true
```

---

## 1. Perfect Square

**Difficulty: Easy**

Return `true` if `num` is a **perfect square** (the square of a whole number), and `false` otherwise.

```java
public static boolean isPerfectSquare(int num)
```

**Example 1:**
```
Input:  num = 16
Output: true
Explanation: 4 * 4 = 16
```

**Example 2:**
```
Input:  num = 14
Output: false
```

**Example 3:**
```
Input:  num = 1
Output: true
```

**Example 4:**
```
Input:  num = 2147395600
Output: true
Explanation: 46340 * 46340 = 2147395600
```

**Example 5:**
```
Input:  num = 2147483647
Output: false
```

**Constraints:**
- `1 <= num <= Integer.MAX_VALUE`


**Follow-up:** Solve it **without** `Math.sqrt`. Guessing every number from 1 upward is too slow for Example 4. Instead, keep a low and high guess and check the middle, cutting the range in half each time (like the guessing game). Watch out: `mid * mid` can overflow an int. How can you compare `mid * mid` with `num` without multiplying?

