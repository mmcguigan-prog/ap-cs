# if Statements

**Unit 2, Lesson 3** | Topics 2.3, 2.4 | Demos: `OneAndTwoWay`, `ElseIfChains`, `NestedIfs`

**References:** Java Quick Reference (String class, Math class, Scanner class)

**Rule for today:** Predict on paper first, then run the code to check. If you were wrong, write down *why*.

---

## Level 1: Traps (2.3)

**Indentation lies.** Predict the output of each. Then fix both so they do what the indentation says.

```java
int y = 2;                              // (A)
if (y > 5);
{
    System.out.println("y is big");
}
System.out.println("done");
```

```java
int score = 40;                         // (B)
if (score >= 50)
    System.out.println("Pass");
    System.out.println("Well done");
System.out.println("End");
```

**Which of these compile?** Assume `int x = 5;` and `boolean ok = false;`. If it doesn't compile, explain why. If it does, write what it prints.

```java
if (x = 5) { System.out.println("five"); }                                       // (1)
if (ok = true) { System.out.println("ok"); }                                      // (2)
if (0 < x < 10) { System.out.println("in range"); }                               // (3)
if (x > 0) System.out.println("a"); System.out.println("b"); else System.out.println("c");   // (4)
```

Number 2 is the dangerous one. Why does Java allow it when number 1 is an error?

## Level 2: else-if Chains (2.4)

**Part A: Trace table.**

```java
public static int bonus(int points) {
    int result = 0;
    if (points >= 100) {
        result = 50;
    } else if (points > 0) {
        result = 5;
    }
    if (points % 25 == 0) {
        result += 10;
    }
    return result;
}
```

| `points` | Which block of the chain ran? | Returned |
|---|---|---|
| 100 | | |
| 30 | | |
| -25 | | |

**Part B: Separate ifs vs. else if.** The only difference is one word.

```java
// Version 1                          // Version 2
if (x > 10) {                         if (x > 10) {
    x = x - 10;                           x = x - 10;
    System.out.print("A");                System.out.print("A");
}                                     } else if (x > 5) {
if (x > 5) {                              x = x - 5;
    x = x - 5;                            System.out.print("B");
    System.out.print("B");            } else {
} else {                                  System.out.print("C");
    System.out.print("C");            }
}                                     System.out.println(" " + x);
System.out.println(" " + x);
```

| `x` starts at | Version 1 prints | Version 2 prints |
|---|---|---|
| 8 | | |
| 12 | | |
| 17 | | |

- Why does Version 1 print two letters for 12 and 17? Can Version 2 ever do that?

**Part C: Order matters.** This method should return `"child"` under 13, `"teen"` for 13 to 19, `"adult"` for 20 to 64 and `"senior"` for 65 and up.

```java
public static String ageGroup(int age) {
    if (age >= 13) {
        return "teen";
    } else if (age >= 20) {
        return "adult";
    } else if (age >= 65) {
        return "senior";
    } else {
        return "child";
    }
}
```

1. What does it return for 8, 15, 40 and 70? Which two `return` lines can **never** run? Why?
2. Fix it by changing only the **order** of the conditions.

## Level 3: The Dangling else (2.4)

```java
public static void check(int a, int b) {
    if (a > 0)
        if (b > 0)
            System.out.println("both positive");
    else
        System.out.println("a is not positive");
    System.out.println("end");
}
```

Predict `check(1, -1)` and `check(-1, 1)`.

- Which `if` does the `else` belong to? What's the rule? Add braces so the message is always true.

## Level 4: Write It (2.3, 2.4)

Write each as a `static` method and test it from `main`.

| Method | Example call | Expected |
|---|---|---|
| `String fileType(String fileName)` | `fileType("Main.java")` | `"code"` |
| | `fileType("cat.png")` or `fileType("cat.jpg")` | `"image"` |
| | `fileType("README")` | `"no extension"` |
| `String roots(double a, double b, double c)` | `roots(1, -5, 6)` | `"two roots: 3.0 and 2.0"` |
| | `roots(1, 2, 1)` | `"one root: -1.0"` |
| | `roots(1, 0, 4)` | `"no real roots"` |

- `fileType` uses `indexOf`. A file with no `"."` has no extension. Any other file is `"other"`.
- `roots` solves ax² + bx + c = 0. Look at b² − 4ac first. What does `Math.sqrt(-16)` return?

**Objects.** Use the `BankAccount` class from Unit 1 Lesson 5 (`activities/_1/_5/UsingObjects.md`). Write `boolean safeWithdraw(BankAccount acct, double amount)`. It withdraws only if `amount` is positive and the account has enough money. It returns `true` if it withdrew.

| Code (in order) | Returns | Balance after |
|---|---|---|
| `BankAccount acct = new BankAccount("Kai", 100.0);` | | `100.0` |
| `safeWithdraw(acct, 30)` | `true` | `70.0` |
| `safeWithdraw(acct, 80)` | `false` | `70.0` |
| `safeWithdraw(acct, -5)` | `false` | `70.0` |
| `safeWithdraw(acct, 70)` | `true` | `0.0` |

**Challenge: Leap years.** A year is a leap year if it's divisible by 4, **except** years divisible by 100 are not, **unless** they're also divisible by 400. Write `boolean isLeapYear(int year)` with nested ifs. Then write it again as one `return` using `&&` and `||`. Test 2024, 1900, 2000 and 2025.

## Level 5: Ticket Price Calculator (2.4 + Scanner)

Write `TicketPrice.java`. Ask for the age (use `nextInt`), the day of the week and whether they're a student (use `nextLine` for both). Then print the price. Under 3 is `$0`, always. Ages 3 to 12 pay `$8`. Ages 65 and up pay `$9`. Everyone else pays `$14`, or `$11` for a student. On `Tuesday`, every ticket that isn't free is `$3` cheaper.

```
Age: 16
Day: Tuesday
Student? yes
Price: $8
```

- If it never asks for the day (or Tuesday never gets the discount), you've hit a bug from Unit 1. What's left over after `nextInt`, and how do you fix it?
- How did you check whether the day is `Tuesday`? Why won't `==` work?
- Add a check: if the age is negative or over 120, print `Invalid age` and nothing else. Where does that check need to go?
