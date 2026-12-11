# LeetCode-Style Challenges

**Unit 2, Lesson 2** | Uses: `&&`, `||`, `!`, precedence, De Morgan's laws, `static` methods that return `boolean`

## 1. Valid Date

**Difficulty: Medium**

A form asks for a birthday as three numbers: month, day and year. Before saving it, the program has to check that the date really exists. April 31 doesn't exist. Neither does February 30, or month 13.

February is the tricky month. It has 29 days in a **leap year** and 28 days otherwise. A year is a leap year if:
- it's divisible by 4,
- **except** years divisible by 100 are not leap years,
- **unless** they're also divisible by 400. Then they are.

So 2024 is a leap year, 1900 is not, and 2000 is.

| Days | Months |
|---|---|
| 31 | January (1), March (3), May (5), July (7), August (8), October (10), December (12) |
| 30 | April (4), June (6), September (9), November (11) |
| 28 or 29 | February (2) |

In a class called `DateCheck`, write these two methods:

```java
public static boolean isLeapYear(int year)
public static boolean isValidDate(int month, int day, int year)
```

**The twist:** each method body must be a **single `return` statement**. No `if`, no loops, no extra variables. The whole answer is one boolean expression. `isValidDate` may call `isLeapYear`.

**Example 1:**
```
Input:  isValidDate(2, 29, 2024)
Output: true
Explanation: 2024 is divisible by 4 and not by 100, so it's a leap year. February 29 exists.
```

**Example 2:**
```
Input:  isValidDate(2, 29, 1900)
Output: false
Explanation: 1900 is divisible by 100 but not by 400, so it isn't a leap year.
```

**Example 3:**
```
Input:  isValidDate(2, 29, 2000)
Output: true
Explanation: 2000 is divisible by 400, so it is a leap year after all.
```

**Example 4:**
```
Input:  isValidDate(4, 31, 2025)
Output: false
Explanation: April has only 30 days.
```

**Example 5:**
```
Input:  isValidDate(13, 1, 2025)
Output: false
Explanation: There is no month 13.
```

**Example 6:**
```
Input:  isValidDate(12, 31, 1999)
Output: true
```

**Constraints:**
- `month`, `day` and `year` can be any `int`, including 0 and negative numbers.
- A valid year is `1` or more.

**Hints:**
- Write `isLeapYear` first. Read the three rules out loud and translate "except" and "unless" into `&&`, `||` and `!`. Test it on 2024, 1900, 2000 and 2025.
- Don't try to write `isValidDate` in one go. Split it into cases. Every month has days 1 to 28. Which months have 29 and 30? Which have 31? When is February 29 allowed?
- `&&` happens before `||`. Use that, and use parentheses where you need a group of `||` to stay together.

**Follow-up:**
1. Write `isInvalidDate(int month, int day, int year)`, which returns the opposite of `isValidDate`. It must still be one `return` statement, and it can't use `!` anywhere. (You may write an `isNotLeapYear` helper with the same rule.) Use De Morgan's laws on each piece. Test it by checking that it never agrees with `isValidDate` for every month from -1 to 14, every day from -1 to 33, and every year from -1 to 2400.
2. Use `isValidDate` and loops to count how many valid dates there are in the years 1 through 400. Then count the years 2001 through 2400. Why are the two answers the same?
