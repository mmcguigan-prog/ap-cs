# LeetCode-Style Challenges

**Unit 1, Lesson 4** | Uses: overloading, `static` methods calling each other, `/` and `%`

This problem is written like the ones on LeetCode. It gives you **method signatures** and asks you to write the bodies, which is also how the AP exam's free-response questions work. Today's problem has **two overloaded methods**, and one should call the other. Having one method do its job by calling another is a big part of the AP free-response questions.

How to read each problem:
- **Examples** show an input and the exact output your method should return.
- **Constraints** tell you what inputs you'll get. You don't need to handle anything outside them, but you do need to handle everything inside them.
- **Follow-up** is an optional harder version.

There's no auto-grader. Put your methods in a class and call every example from `main`:

```java
System.out.println(convert(100));   // should print 202
```

---

## 1. Change of Base

**Difficulty: Medium**

We write numbers in base 10, but computers use base 2 (binary), and other bases are useful too. In base 7, the digits go 0 through 6, and each place is worth 7 times the one to its right. For example, 100 in base 7 is `202`, because 2 × 49 + 0 × 7 + 2 × 1 = 100.

Write **two overloaded methods**:

```java
public static String convert(int num)            // converts to base 7
public static String convert(int num, int base)  // converts to any base from 2 to 10
```

The one-parameter version should be **one line long**. (How can one overload use the other?)

**Example 1:**
```
Input:  convert(100)
Output: "202"
```

**Example 2:**
```
Input:  convert(-7)
Output: "-10"
```

**Example 3:**
```
Input:  convert(0)
Output: "0"
```

**Example 4:**
```
Input:  convert(10, 2)
Output: "1010"
```

**Example 5:**
```
Input:  convert(255, 8)
Output: "377"
```

**Example 6:**
```
Input:  convert(-255, 2)
Output: "-11111111"
```

**Constraints:**
- `Integer.MIN_VALUE < num <= Integer.MAX_VALUE`
- `2 <= base <= 10`

**Hints:**
- `num % base` gives the last digit in the new base, and `num / base` removes it. You get the digits **backward**, so build the String by putting each new digit in **front**: `digits = digit + digits;`
- What does `%` do with a negative number? Try `-7 % 7` and `-8 % 7`.

**Follow-up:** Support bases up to 16, where the digits 10 through 15 are written `A` through `F`. `convert(255, 16)` should give `"FF"`, and `convert(-48879, 16)` should give `"-BEEF"`. Write a helper method that turns one digit into its symbol.
