# LeetCode-Style Challenges

**Unit 1, Lesson 4** | Uses: overloading, `static` methods calling each other, `/` and `%`

## 1. Change of Base

**Difficulty: Medium**

We write numbers in base 10, but computers use base 2 (binary), and other bases are useful too. In base 7, the digits go 0 through 6, and each place is worth 7 times the one to its right. For example, 100 in base 7 is `202`, because 2 × 49 + 0 × 7 + 2 × 1 = 100.

In a class called ConvertBase, write **two overloaded methods**:

```java
public static String convert(int num)            // converts to base 7
public static String convert(int num, int base)  // converts to any base from 2 to 10
```

The one-parameter version should be **one line long**. (How can one overload use the other?)

In another class, in the main method, ask for a number and base from the user using Scanner, then print the output of the convert methods.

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
- `num % base` gives the last digit in the new base, and `num / base` removes it. You can use a String to put the new digits together.
- What does `%` do with a negative number? Try `-7 % 7` and `-8 % 7`.

