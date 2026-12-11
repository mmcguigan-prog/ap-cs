# LeetCode-Style Challenges

**Unit 2, Lesson 4** | Uses: `while` loops, `%` and `/`, `static` methods calling each other, `&&` and `!=`

## 1. Happy Number

**Difficulty: Easy**

Start with a positive whole number. Replace it with the **sum of the squares of its digits**. Then do the same thing to the new number, and keep going.

For 19: 1² + 9² = 82. Then 8² + 2² = 68. Then 6² + 8² = 100. Then 1² + 0² + 0² = 1.

Once you reach 1, you stay at 1 forever (1² = 1). A number that reaches 1 is called **happy**. Some numbers never reach 1. They go around and around in the same loop of numbers forever. Those numbers are **unhappy**.

Write two methods:

```java
public static int next(int n)          // the sum of the squares of n's digits
public static boolean isHappy(int n)   // true if n is happy
```

`isHappy` should call `next`.

**Example 1:**
```
Input:  n = 19
Output: true
Explanation: 19 -> 82 -> 68 -> 100 -> 1
```

**Example 2:**
```
Input:  n = 2
Output: false
Explanation: 2 -> 4 -> 16 -> 37 -> 58 -> 89 -> 145 -> 42 -> 20 -> 4 -> 16 -> ...
             It's back at 4, so it repeats the same 8 numbers forever and never reaches 1.
```

**Example 3:**
```
Input:  n = 7
Output: true
Explanation: 7 -> 49 -> 97 -> 130 -> 10 -> 1
```

**Example 4:**
```
Input:  n = 1
Output: true
Explanation: It's already 1. The loop doesn't need to run at all.
```

**Example 5:**
```
Input:  n = 1111111
Output: true
Explanation: 1111111 -> 7 -> 49 -> 97 -> 130 -> 10 -> 1
```

**Example 6:**
```
Input:  n = 2147483647
Output: false
Explanation: 2147483647 -> 260 -> 40 -> 16 -> 37 -> 58 -> 89 -> 145 -> 42 -> 20 -> 4 -> ...
```

**Constraints:**
- `1 <= n <= Integer.MAX_VALUE`

**Hints:**
- `n % 10` is the last digit of `n`, and `n / 10` removes it. Test `next` first: `next(19)` should be `82` and `next(100)` should be `1`.
- You can't loop forever waiting to see if you reach 1. Here's a fact you can use: **every unhappy number eventually reaches 4.** So keep going until you reach 1 or 4.

**Follow-up:** Pretend you don't know the fact about 4. You still can't loop forever, and you can't store every number you've seen. Solve it with just **two** `int` variables, `slow` and `fast`. Each pass, `slow` moves one step (`next` once) and `fast` moves two steps (`next` twice). Why must they eventually land on the same number? And once they do, how can you tell whether `n` was happy?
