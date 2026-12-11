# Loops

**Unit 2, Lesson 4** | Topics 2.7, 2.8 | Demos: `WhileLoops`, `ForLoops`, `CountingIterations`

**References:** Java Quick Reference (String class)

**Rule for today:** Predict on paper first, then run the code to check. If you were wrong, write down *why*.

---

## Warm-Up: Parts of a Loop

1. Label the three parts of this header: `for (int i = 3; i < 10; i += 2)`. Which part runs only once? Which part runs right **after** the body each time?
2. Which loop fits better, `for` or `while`? (a) Print the numbers 1 to 100. (b) Keep asking for a password until the user types the right one.

## Level 1: Trace Tables (2.7)

For each loop, make a trace table with one row per time the body runs. Write the values **at the end** of each pass. Then write what prints.

**Trace 1**
```java
int n = 1;
int sum = 0;
while (sum < 20) {
    sum += n;
    n += 2;
}
System.out.println(n + " " + sum);
```

Use columns `Pass`, `sum`, `n`, starting with the row `start | 0 | 1`. What pattern do the values of `sum` follow? Why?

**Trace 2**
```java
String word = "loops";
String result = "";
int i = word.length() - 1;
while (i >= 0) {
    result = result + word.substring(i, i + 1);
    i -= 2;
}
System.out.println(result + " " + i);
```

Why is `i` negative at the end? Is that a problem?

## Level 2: How Many Times? (2.7, 2.8)

**Part A:** How many times does the body run? Don't run the code until you've filled in every row.

| # | Loop | Your prediction | Actual |
|---|---|---|---|
| 1 | `for (int i = 0; i < 10; i++)` | | |
| 2 | `for (int i = 0; i <= 10; i++)` | | |
| 3 | `for (int i = 5; i < 5; i++)` | | |
| 4 | `for (int i = 10; i >= 0; i -= 2)` | | |
| 5 | `for (int i = 1; i < 100; i *= 2)` | | |
| 6 | `int h = 100; while (h > 1) { h /= 2; }` | | |

1. Write a formula for how many times `for (int i = a; i < b; i++)` runs when `a <= b`. Then do the same for `i <= b`.
2. Number 3 runs 0 times. Is that an error? For number 6, what is `h` after the loop ends?
3. Check your answers: put `count++;` in the body and print `count` after the loop.

**Part B: Convert.** Rewrite each loop as the other kind. Your version must print exactly the same thing.

```java
// (1) rewrite as a while loop
for (int i = 10; i > 0; i -= 3) {
    System.out.print(i + " ");
}

// (2) rewrite as a for loop
int p = 1;
while (p < 200) {
    System.out.print(p + " ");
    p *= 3;
}
```

- After loop (2) ends, what is `p`? Can you ask the same question about `i` after loop (1)? Why not?
- When you turn a `for` into a `while`, where does the update go? What happens if you put it at the **top** of the body instead?

## Level 3: What Goes Wrong? (2.7, 2.8)

**Part A:** Each loop is supposed to print the numbers 1 to 5. None of them do. Say what actually happens, then fix it.

```java
// (1)
int j = 1;
while (j <= 5); {
    System.out.println(j);
    j++;
}

// (2)
int m = 1;
while (m != 6) {
    System.out.println(m);
    m += 2;
}

// (3)
for (int n = 1; n < 5; n++) {
    System.out.println(n);
}
```

- (1) compiles. Why does it never stop? (Compare it to the `;` after an `if` from last class.)

**Part B: Which of these compile?** If it doesn't, explain why. If it does, write what it prints.

```java
// A
for (int i = 0; i < 3; i++) {
    System.out.print(i);
}
System.out.println(i);

// B
for (int i = 0; i < 3; i++) {
    System.out.print(i);
}
for (int i = 0; i < 3; i++) {
    System.out.print(i);
}
```
Write one rule that explains A and B together.

**Part C: return inside a loop.** A `return` ends the whole method right away, even in the middle of a loop. This method should check whether a String has an `"e"` anywhere.

```java
public static boolean containsE(String s) {
    for (int i = 0; i < s.length(); i++) {
        if (s.substring(i, i + 1).equals("e")) {
            return true;
        } else {
            return false;
        }
    }
    return false;
}
```

1. Predict `containsE("hello")`, `containsE("eel")` and `containsE("sky")`. Find the bug and fix it.
2. In your fixed version, delete the last `return false;` and compile. What's the error? Why does Java insist on it?

## Level 4: Write It (2.7, 2.8)

Write each as a `static` method and test it from `main`. Decide whether a `for` or a `while` fits better.

| Method | Example call | Expected |
|---|---|---|
| `int powerOfTwoAtLeast(int n)` | `powerOfTwoAtLeast(100)` | `128` |
| | `powerOfTwoAtLeast(1)` | `1` |
| `String everyOther(String str)` (letters at indexes 0, 2, 4, ...) | `everyOther("computer")` | `"cmue"` |
| `int yearsToDouble(double start, double rate)` | `yearsToDouble(1000.0, 0.05)` | `15` |
| | `yearsToDouble(500.0, 0.10)` | `8` |

For `yearsToDouble`, use the `BankAccount` class from Unit 1 Lesson 5 (`activities/_1/_5/UsingObjects.md` has the code). Make an account with `start` dollars. Each year, deposit the interest (`balance * rate`). Return how many years it takes until the balance is **at least** double the start. The "rule of 72" says money doubles in about `72 / percent` years. Does it match? Does the starting amount matter?

## Level 5: Loops and Scanner (2.7)

1. **Input validation.** Write `int askOneToTen(Scanner input)`. It keeps asking until the user enters a number from 1 to 10, then returns it. If the user types `0`, print `0 is not from 1 to 10.` and ask again. Write the `while` condition using `||`. Then write it again using `!` and `&&`.

2. **Sentinel loop.** Read numbers until the user enters `-1`. The `-1` is a **sentinel**: it means "stop," and it is **not** part of the data. Print how many numbers there were and their average. Prompt with `Number (-1 to stop): `. For the input `4`, `5`, `8`, `-1` it should print `Count: 3` and `Average: 5.666666666666667`.
   - If your average printed `5`, what went wrong? Fix it with a cast.
   - Make sure the `-1` isn't added or counted. Where does the `nextInt()` call need to go?
   - What happens if the user types `-1` first? Fix it so it prints `No numbers entered.` instead.
