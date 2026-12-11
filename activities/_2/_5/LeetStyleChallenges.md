# LeetCode-Style Challenges

**Unit 2, Lesson 5** | Uses: `while` loops, extracting digits with `%` and `/`, counting, overflow

## 1. Nth Digit

**Difficulty: Medium**

Write every positive integer in a row, with no spaces:

```
123456789101112131415161718192021...
```

This makes one endless sequence of digits. The 1st digit is `1`, the 9th digit is `9`, the 10th digit is `1` (the start of 10), and the 11th digit is `0` (the end of 10).

Write a method that returns the digit at position `n`. Positions start at **1**.

```java
public static int findNthDigit(int n)
```

**Example 1:**
```
Input:  n = 3
Output: 3
Explanation: The first nine digits are 1 through 9, so the 3rd digit is 3.
```

**Example 2:**
```
Input:  n = 11
Output: 0
Explanation: 1234567891011...
             Positions 10 and 11 are the "1" and "0" of 10.
```

**Example 3:**
```
Input:  n = 15
Output: 2
Explanation: 10 uses positions 10-11, 11 uses 12-13, and 12 uses 14-15.
             The 15th digit is the "2" in 12.
```

**Example 4:**
```
Input:  n = 190
Output: 1
Explanation: The 9 one-digit numbers use 9 positions. The 90 two-digit numbers use 180 more.
             That's 189 positions, ending with the last "9" of 99.
             Position 190 is the first digit of 100.
```

**Example 5:**
```
Input:  n = 1000
Output: 3
```

**Example 6:**
```
Input:  n = 1000000
Output: 1
```

**Constraints:**
- `1 <= n <= 1,000,000`
- Don't use Strings. Use `%` and `/` to work with digits.

**Hints:**
- Write a helper method `digitCount(int num)` that returns how many digits `num` has.
- Walk through the numbers 1, 2, 3, ... and subtract each one's digit count from `n`. When `n` is small enough to land **inside** the current number, stop.
- Once you know the number and which of its digits you want, how many times do you need to divide by 10 before `% 10` gives you that digit?

**Follow-up:** Make it work for any `n` up to `Integer.MAX_VALUE`, and make it fast.

```
Input:  n = 1000000000
Output: 1

Input:  n = 2147483647
Output: 2
```

Don't check numbers one at a time. Skip whole groups instead: there are 9 one-digit numbers (9 digits), 90 two-digit numbers (180 digits), 900 three-digit numbers (2,700 digits), and so on. Find the group `n` lands in, then do the math to jump straight to the right number.

Watch out: there are 900,000,000 nine-digit numbers. How many digits is that? Does it fit in an `int`? Find a way to decide whether `n` is past the end of a group **without** computing a number that big.
