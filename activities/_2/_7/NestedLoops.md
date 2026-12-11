# Nested Loops

**Unit 2, Lesson 7** | Topic 2.11 | Demos: `NestedLoopBasics`, `Patterns`, `PairsAndFlags`

**Rule for today:** Predict on paper first, then run the code to check. If you were wrong, write down *why*.

---

## Warm-Up: The Inner Loop Runs All the Way

```java
for (int i = 1; i <= 3; i++) {
    for (int j = 1; j <= 2; j++) {
        System.out.println(i + " " + j);
    }
}
```

1. Fill in a trace table with one row for each time the `println` runs.

   | i | j |
   |---|---|
   | | |

2. How many lines print? How could you get that number without tracing?
3. Which variable changes faster, `i` or `j`?
4. What is `j` right after the inner loop finishes each time? Why doesn't it stay that way for the next value of `i`?

## Level 1: Predict the Output (2.11)

Write exactly what each one prints. Watch where the `println` is.

```java
// (1)
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 4; j++) {
        System.out.print("*");
    }
    System.out.println();
}

// (2)
for (int i = 1; i <= 4; i++) {
    for (int j = 1; j <= i; j++) {
        System.out.print(j);
    }
    System.out.println();
}

// (3)
for (int i = 4; i >= 1; i--) {
    for (int j = 1; j <= i; j++) {
        System.out.print(i);
    }
    System.out.println();
}

// (4)
for (int i = 1; i <= 2; i++) {
    for (int j = 1; j <= 3; j++) {
        System.out.print(i * j + " ");
    }
}
System.out.println("done");

// (5)
String s = "";
for (int i = 0; i < 3; i++) {
    for (int j = i; j < 3; j++) {
        s += j;
    }
    s += "|";
}
System.out.println(s);
```

- (2) and (3) look almost the same. What's the one change that makes (3) print the row number instead of counting up?

**Trace it.** Fill in a row every time `total += i * j` runs. What prints?

```java
int total = 0;
for (int i = 1; i <= 3; i++) {
    for (int j = i; j <= 3; j++) {
        total += i * j;
    }
}
System.out.println(total);
```

| i | j | i * j | total |
|---|---|---|---|
| | | | |

## Level 2: How Many Times? (2.11)

How many times does `count++` run? Try to answer **without** tracing every step: count how many times the inner loop runs for each value of the outer variable, then add.

| # | Loops | Your prediction | Actual |
|---|---|---|---|
| 1 | `for (int i = 0; i < 5; i++)` <br> `for (int j = 0; j < 3; j++)` | | |
| 2 | `for (int i = 0; i < 5; i++)` <br> `for (int j = 0; j < i; j++)` | | |
| 3 | `for (int i = 0; i < 5; i++)` <br> `for (int j = 0; j <= i; j++)` | | |
| 4 | `for (int i = 0; i < 5; i++)` <br> `for (int j = i + 1; j < 5; j++)` | | |
| 5 | `for (int i = 0; i < 3; i++)` <br> `int j = 1; while (j < 20) { count++; j *= 2; }` | | |
| 6 | `for (int i = 1; i <= 6; i++)` <br> `int j = i; while (j > 0) { count++; j -= 2; }` | | |
| 7 | `int k = 0; while (k < 3) { ... k++; }` <br> `for (int j = 0; j < 10; j += 3)` | | |

- In #2 the outer loop goes up to `i < n`. Write a formula for the count in terms of `n`. Check it with `n = 10`.
- #2 and #4 give the same answer. Why? (Hint: write out how many times the inner loop runs for each `i` in both.)

**What goes wrong?** Predict what each one does, then explain the bug and fix it.

```java
// (1) Supposed to print 3 rows of 3 stars
int j = 0;
for (int i = 0; i < 3; i++) {
    while (j < 3) {
        System.out.print("*");
        j++;
    }
    System.out.println();
}

// (2) Supposed to print 9 pairs. Don't run this one without a plan to stop it!
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; i++) {
        System.out.print(i + "" + j + " ");
    }
}
```

**Which of these compile?** For each one that doesn't, explain why.

```java
// A
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        System.out.print(j);
    }
    System.out.println(j);
}

// B
for (int i = 0; i < 3; i++) {
    for (int i = 0; i < 3; i++) {
        System.out.print(i);
    }
}

// C
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        System.out.print(j);
    }
    for (int j = 0; j < i; j++) {
        System.out.print("-");
    }
    System.out.println();
}
```

C uses `j` twice. Why is that allowed when B isn't? What does C print?

## Level 3: Patterns (2.7, 2.11, 1.4, 1.9)

Write each as a `static void` method. The outer loop is the **rows**. The inner loop builds **one row**.

| Method | Example call | Expected |
|---|---|---|
| `void rightTriangle(int n)` | `rightTriangle(4)` | `*`<br>`**`<br>`***`<br>`****` |
| `void numberTriangle(int n)` | `numberTriangle(4)` | `1`<br>`1 2`<br>`1 2 3`<br>`1 2 3 4` |
| `void hollowBox(int width, int height)` | `hollowBox(5, 4)` | `*****`<br>`*   *`<br>`*   *`<br>`*****` |

- `numberTriangle` has no space at the **end** of each row. How do you print a space between numbers but not after the last one?
- `hollowBox` needs an `if` inside the inner loop. Which `(row, col)` spots get a star? What does `hollowBox(2, 2)` print?

**Times table.** Write `void timesTable(int n)` that prints an `n` by `n` multiplication table with the columns lined up. Every number takes up 4 spaces. `timesTable(5)`:

```
   1   2   3   4   5
   2   4   6   8  10
   3   6   9  12  15
   4   8  12  16  20
   5  10  15  20  25
```

**Put it together.** In `main`, ask for a size with Scanner. If it isn't from 1 to 9, keep asking (an input validation loop from Lesson 4). Then print all four patterns at that size (use the size for both the width and height of the box).

```
Size (1 to 9): 0
Try again. Size (1 to 9): 12
Try again. Size (1 to 9): 4
*
**
...
```

Why does `timesTable` need the size to be at most 9 to stay lined up?

**Challenge: Diamond.** Write `void diamond(int n)`. `diamond(3)` prints:

```
  *
 ***
*****
 ***
  *
```

For row `r` of the top half, how many spaces come before the stars? How many stars are there? (Make a small table for `r = 1, 2, 3` and look for the pattern.) Use a helper method that prints one row, so you don't write the same loops twice.

## Level 4: Pairs and Strings (2.10, 2.11)

```java
String s = "ABC";
for (int i = 0; i < s.length(); i++) {
    for (int j = 0; j < s.length(); j++) {
        System.out.print(s.substring(i, i + 1) + s.substring(j, j + 1) + " ");
    }
}
```

1. Predict the output.
2. Predict it again with `int j = i + 1` as the start of the inner loop. Then with `int j = i`.
3. Which version gives every pair of **different positions** exactly once? How many pairs would it give for a String of length 10?

**Write it.** Use `substring(i, i + 1)` for single letters.

| Method | Example call | Expected |
|---|---|---|
| `boolean hasRepeat(String str)` | `hasRepeat("planet")` | `false` |
| | `hasRepeat("banana")` | `true` |
| `int countEqualPairs(String str)` | `countEqualPairs("banana")` | `4` |
| | `countEqualPairs("aaaa")` | `6` |
| `String firstRepeat(String str)` | `firstRepeat("programming")` | `"r"` |
| | `firstRepeat("abcba")` | `"a"` |
| | `firstRepeat("planet")` | `""` |

- `firstRepeat` returns the first letter, reading left to right, that shows up again later in the String. Return `""` if there isn't one.
- `hasRepeat` and `firstRepeat` should stop **both** loops as soon as they find an answer. Don't use `break`, and don't `return` from inside the loops. Use a `boolean` flag (or the result itself) in **both** loop conditions.
- Add a counter to `hasRepeat` that counts how many times the `if` runs. How many comparisons does it make for `"banana"`? For `"planet"`?
- `countEqualPairs("banana")` is 4. List the 4 pairs of positions.
- Why can't `countEqualPairs` stop early?

## Level 5: Dice and Points (1.11, 1.13, 2.9, 2.11)

Use the `Die` class from Unit 1 Lesson 5 (the code is in `activities/_1/_5/UsingObjects.md`).

**Part A: All 36 outcomes.**
1. Write `int waysToRoll(int total)`. Use nested loops over both dice (1 to 6 each) to count how many of the 36 outcomes add up to `total`. No randomness.
2. In `main`, loop over every total from 2 to 12 and print `7: 6 ways`. Add up all the ways. What should the sum be?
3. Now make two `Die` objects. For each total, roll the pair 36,000 times and count how often that total comes up. Print it next to the number of ways:
   ```
   2: 1 ways, expected 1000, simulated 959
   ...
   7: 6 ways, expected 6000, simulated 6182
   ```
   Why is the expected number `ways * 1000`? Your simulated numbers will be different every run. How close are they?
4. How many times does `roll()` get called in step 3 in all? (Count the loops.)

**Part B: Points in a circle.**

Java's `Point` class (from Unit 1 Lesson 5) has `distance(Point other)`. Write `int latticeCount(int r)`: count every grid point `(x, y)` with whole-number coordinates whose distance from `(0, 0)` is at most `r`. Use nested loops for `x` and `y`. What range should each one go over?

| Call | Expected |
|---|---|
| `latticeCount(1)` | `5` |
| `latticeCount(2)` | `13` |
| `latticeCount(10)` | `317` |

Print `latticeCount(r)` next to `Math.PI * r * r` for `r = 1` to `5`, then `10` and `100`. What do you notice as `r` gets bigger? Why does that make sense?
