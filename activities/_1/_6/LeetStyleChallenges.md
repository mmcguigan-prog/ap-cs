# LeetCode-Style Challenges

**Unit 1, Lesson 6** | Uses: `length`, `substring`, `equals`, loops over a String, building a new String, helper methods

This problem is written like the ones on LeetCode. It gives you **method signatures** and asks you to write the bodies, which is also how the AP exam's free-response questions work. The first AP free-response question almost always involves String methods like these.

How to read each problem:
- **Examples** show an input and the exact output your method should return.
- **Constraints** tell you what inputs you'll get. You don't need to handle anything outside them, but you do need to handle everything inside them.
- **Follow-up** is an optional harder version.

There's no auto-grader. Put your methods in a class and call every example from `main`. When a method returns a String, print it inside quotes so you can see extra spaces:

```java
System.out.println("\"" + countAndSay(4) + "\"");   // should print "1211"
```

---

## 1. Count and Say

**Difficulty: Medium**

This is a famous sequence where each term **describes** the one before it, out loud:

- Term 1 is `"1"`.
- Term 2 describes term 1, which is "one 1": `"11"`
- Term 3 describes term 2, which is "two 1s": `"21"`
- Term 4 describes term 3, which is "one 2, one 1": `"1211"`
- Term 5 describes term 4, which is "one 1, one 2, two 1s": `"111221"`

Return term `n`. Write a helper method `describe` that turns one term into the next. `countAndSay` should call it.

```java
public static String countAndSay(int n)
public static String describe(String term)
```

**Example 1:**
```
Input:  countAndSay(1)
Output: "1"
```

**Example 2:**
```
Input:  countAndSay(4)
Output: "1211"
```

**Example 3:**
```
Input:  countAndSay(6)
Output: "312211"
```

**Example 4:**
```
Input:  describe("111221")
Output: "312211"
Explanation: three 1s, two 2s, one 1.
```

**Example 5:**
```
Input:  countAndSay(10)
Output: "13211311123113112211"
```

**Constraints:**
- `1 <= n <= 30`

**Hint:** In `describe`, look at a digit, then count how many times in a row it repeats. Add the count and the digit to your answer, and jump ahead to the first different digit.

**Follow-up:** `countAndSay(30)` has 4462 characters. Print the length of each term from 1 to 30. Each term is about 30% longer than the one before it. Divide each length by the one before it to check.
