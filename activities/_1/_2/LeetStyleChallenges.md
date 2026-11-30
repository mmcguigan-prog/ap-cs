# LeetCode-Style Challenges

**Unit 1, Lesson 2** | Uses: `/`, `%`, casting, `Integer.MAX_VALUE` and `Integer.MIN_VALUE`, compound operators

These problems are written like the ones on LeetCode. Each one gives you a **method signature** and asks you to write the body, which is also how the AP exam's free-response questions work.

How to read each problem:
- **Examples** show an input and the exact output your method should return.
- **Constraints** tell you what inputs you'll get. You don't need to handle anything outside them, but you do need to handle everything inside them.
- **Follow-up** is an optional harder version.

There's no auto-grader. Put your methods in one class and call every example from `main`:

```java
System.out.println(reverse(123));   // should print 321
```

---

## 1. Reverse the Digits

**Difficulty: Medium**

Given an `int x`, return `x` with its digits reversed. If the reversed number would be outside the range of an `int`, return `0`.

**You may not use `long`, `double`, or `String`** anywhere in your method.

```java
public static int reverse(int x)
```

**Example 1:**
```
Input:  x = 123
Output: 321
```

**Example 2:**
```
Input:  x = -120
Output: -21
Explanation: Reversed, -120 would be -021. The leading zero disappears.
```

**Example 3:**
```
Input:  x = 1534236469
Output: 0
Explanation: The reversed number, 9646324351, is bigger than Integer.MAX_VALUE (2147483647).
```

**Example 4:**
```
Input:  x = 1463847412
Output: 2147483641
Explanation: Just barely fits: 2147483641 is less than Integer.MAX_VALUE.
```

**Example 5:**
```
Input:  x = -2147483648
Output: 0
```

**Constraints:**
- `Integer.MIN_VALUE <= x <= Integer.MAX_VALUE`


**Follow-up:** Write `public static int digitSum(int x)` that returns the sum of the digits of `x` (for example, `digitSum(4096)` is `19`). Then write `digitalRoot`, which keeps summing the digits until there's only one digit left.

---

## 2. Palindrome Number

**Difficulty: Easy**

A **palindrome** reads the same forward and backward. Return `true` if the digits of `x` form a palindrome, and `false` otherwise.

**You may not use `String`.** Work with the digits using `/` and `%`.

```java
public static boolean isPalindrome(int x)
```

**Example 1:**
```
Input:  x = 121
Output: true
```

**Example 2:**
```
Input:  x = -121
Output: false
Explanation: Reading it backward gives 121-, which isn't the same.
```

**Example 3:**
```
Input:  x = 10
Output: false
Explanation: Reading it backward gives 01.
```

**Example 4:**
```
Input:  x = 0
Output: true
```

**Example 5:**
```
Input:  x = 2147447412
Output: true
```

**Constraints:**
- `Integer.MIN_VALUE <= x <= Integer.MAX_VALUE`

**Follow-up:** If you reverse all of `x` and compare, some inputs make the reversed number overflow. Example 5 is close to that limit. Can you solve it by reversing only **half** of the digits? How do you know when you've reached the middle?
