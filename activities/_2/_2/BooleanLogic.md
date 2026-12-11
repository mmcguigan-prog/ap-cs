# Boolean Logic

**Unit 2, Lesson 2** | Topics 2.1, 2.2, 2.5, 2.6 | Demos: `Algorithms`, `LogicalOperators`, `EquivalentExpressions`

**References:** Java Quick Reference (String class, Math class)

**Rule for today:** Predict on paper first, then run the code to check. If you were wrong, write down *why*.

---

## Level 1: Algorithms (2.1)

An **algorithm** is a list of steps that solves a problem. It's built from **sequencing** (steps in order), **selection** (a yes/no decision) and **repetition** (steps that run again and again). This algorithm rolls two dice until you get doubles and reports how many rolls it took.

```
1. Set count to 0.
2. Roll both dice.
3. Add 1 to count.
4. If the two dice show the same number, go to step 6.
5. Go back to step 2.
6. Print count.
```

1. Label each step as sequencing, selection or repetition. Which step decides when the repeating stops?
2. Write the condition in step 4 as a Java boolean expression. The dice are `Die` objects called `d1` and `d2`.
3. **Order matters.** What would print if steps 3 and 4 swapped places? What if step 1 moved to between steps 2 and 3?

**Write your own.** In plain English steps (no Java), write an algorithm for a login screen. The user gets up to 3 tries. A correct password prints `Welcome` and stops. Missing all 3 prints `Locked`. Label your steps, then trade with a partner and try to break theirs.

## Level 2: Relational and Logical Operators (2.2, 2.5)

A relational operator (`<`, `<=`, `>`, `>=`, `==`, `!=`) compares two values and gives back a `boolean`. Logical operators combine booleans:

| Operator | Meaning | `true` when... |
|---|---|---|
| `&&` | and | **both** sides are true |
| `\|\|` | or | **at least one** side is true |
| `!` | not | the value is false |

**Precedence:** `!` happens first, then relational operators like `<` and `==`, then `&&`, then `||`. Parentheses beat everything. **Predict and confirm.** Use `int a = 4;`, `int b = 7;`, `boolean t = true;` and `boolean f = false;`.

| # | Code | Your prediction | Actual |
|---|---|---|---|
| 1 | `t \|\| f && f` | | |
| 2 | `(t \|\| f) && f` | | |
| 3 | `a < b == t` | | |
| 4 | `b / 2 == 3.5` | | |

- Numbers 1 and 2 differ only by parentheses. Why do they give different answers? What do you get if you read number 1 left to right?
- Number 4 is a trick. Use what you know about integer division to explain it.

**Which of these compile?** For each one that doesn't, explain why.
```java
boolean c1 = 3 < a < 10;
boolean c2 = !a < b;
boolean c3 = "cat" < "dog";
boolean c4 = t != f;
```

`c1` is how you'd write it in math class. Why can't Java do it? `c4` compiles. When is `p != q` true? (You'll use this in Level 5.)

## Level 3: Short-Circuit Evaluation (2.5)

Java evaluates `&&` and `||` from left to right, and it **stops as soon as it knows the answer**. `false && anything` is `false`, and `true || anything` is `true`, so Java never looks at the right side. This helper prints its label so you can see which parts actually run:

```java
public static boolean say(String label, boolean value) {
    System.out.print(label + " ");
    return value;
}
```

Predict the **entire** line each one prints (the labels, then the result).

| # | Code | Your prediction | Actual |
|---|---|---|---|
| 1 | `System.out.println(say("A", true) \|\| say("B", false));` | | |
| 2 | `System.out.println(say("A", false) && say("B", true));` | | |
| 3 | `System.out.println(say("A", false) && say("B", true) \|\| say("C", true));` | | |
| 4 | `System.out.println(say("A", true) \|\| say("B", false) && say("C", false));` | | |

Number 4 surprises most people. Use precedence to explain why neither `B` nor `C` prints.

**Crash or not?** Use `int count = 0;`, `int total = 50;` and `String name = null;`. Write the value it prints, or the exception it throws.

| # | Code | Prints or crashes? |
|---|---|---|
| 1 | `System.out.println(count != 0 && total / count > 10);` | |
| 2 | `System.out.println(total / count > 10 && count != 0);` | |
| 3 | `System.out.println(name.length() > 3 && name != null);` | |

Write a rule: when one check protects another, which one goes first? Then write a safe expression that's `true` when the String `word` has more than 5 letters. It must not crash if `word` is `null`.

## Level 4: Equivalent Expressions (2.6)

Two boolean expressions are **equivalent** if they give the same answer for **every** input. To show they're *not*, you only need one input where they differ (a **counterexample**).

**Part A: De Morgan's laws.** Fill in the truth table. Which two columns match?

| `p` | `q` | `!(p && q)` | `!p \|\| !q` | `!p && !q` |
|---|---|---|---|---|
| true | true | | | |
| true | false | | | |
| false | true | | | |
| false | false | | | |

That's **De Morgan's law**: `!(p && q)` is the same as `!p || !q`, and `!(p || q)` is the same as `!p && !q`. When `!` moves inside, `&&` and `||` swap.

**Part B: Equivalent or not?** If not, give a counterexample. `a`, `b` and `c` are booleans.

| # | Expression 1 | Expression 2 | Equivalent? |
|---|---|---|---|
| 1 | `!(a && b) \|\| c` | `!a \|\| !b \|\| c` | |
| 2 | `a \|\| b && c` | `(a \|\| b) && c` | |

**Part C: Comparing objects.** `==` on objects checks whether two variables refer to the **same object**. `equals` checks whether they have the **same contents**. (Add `import java.awt.Point;`.)

```java
String s1 = "java";
String s2 = new String("java");
String s3 = null;
Point p1 = new Point(1, 2);
Point p2 = new Point(1, 2);
```

| # | Code | Your prediction | Actual |
|---|---|---|---|
| 1 | `s1 == s2` | | |
| 2 | `p1.equals(p2)` | | |
| 3 | `s1.equals(s3)` | | |
| 4 | `s3.equals(s1)` | | |

Numbers 3 and 4 compare the same two Strings. Why does only one of them crash? Why is `==` the right way to check for `null`, but the wrong way to compare two Strings?

## Level 5: Write It (2.5, 2.6)

Write each as a `static` method and test it from `main`. **Every method body is one `return` statement.** No `if`.

| Method | Example call | Expected |
|---|---|---|
| `boolean inCircle(double x, double y, double r)` | `inCircle(3, 4, 5)` | `true` (on the edge counts) |
| | `inCircle(3, 4.1, 5)` | `false` |
| `boolean isValidUsername(String name)` | `isValidUsername("ada_99")` | `true` |
| | `isValidUsername("ada lovelace")` | `false` |
| | `isValidUsername("x@y.com")` | `false` |
| `boolean xor(boolean p, boolean q)` | `xor(true, false)` | `true` |
| | `xor(true, true)` | `false` |

- `inCircle`: (x, y) is inside a circle of radius `r` centered at (0, 0) if its distance from the center is at most `r`. Use `Math.sqrt`.
- `isValidUsername`: 3 to 12 characters, no spaces, and no `"@"`. Use `length` and `indexOf`.
- `xor` is `true` when **exactly one** is true. Write it using only `&&`, `||` and `!`. Then find a much shorter answer from Level 2.

**Part B: Dice.** Use the `Die` class from Unit 1, Lesson 5 (`activities/_1/_5/UsingObjects.md` has the code).

1. Write `boolean isDoubles(Die a, Die b)`. Make `Die d1 = new Die();` and `Die d3 = new Die(8);`. **Before rolling either one**, what does `isDoubles(d1, d3)` return? Why?
2. Turn your Level 1 algorithm into `int rollsUntilDoubles(Die a, Die b)` that uses `isDoubles`. Call it 100,000 times and print the average. What number does it get close to? Why?

**Part C: Scanner.** A movie theater has three discounts. **Child:** under 13. **Senior:** 65 or older. **Student:** says `yes` to being a student, and is not a child or senior.

Ask for the age with `nextInt` and the student answer with `nextLine`. Store each discount in a `boolean`, print each one, then print whether the person pays full price (no discount at all).

```
Age: 15
Student (yes/no): yes
Child discount: false
Senior discount: false
Student discount: true
Full price: false
```

- Watch out for the leftover newline bug from Unit 1, Lesson 3. What do you need between `nextInt` and `nextLine`?
- Write `Full price` two ways: with `!(... || ... || ...)`, and without parentheses using De Morgan. Test ages 15, 30 and 70.
