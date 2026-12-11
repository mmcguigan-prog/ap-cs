# Selection and Iteration Algorithms

**Unit 2, Lesson 5** | Topic 2.9 | Demos: `SumMinMax`, `DigitsAndDivisors`, `SomeAllTrials`

**References:** Java Quick Reference (Math class)

**Rule for today:** Predict on paper first, then run the code to check. If you were wrong, write down *why*.

---

## Warm-Up: Name the Pattern (2.9)

Most loops on the AP exam are one of a few standard algorithms: **sum/average**, **min/max**, **count**, **some/all**, **digits**, and **random trials**. Name the algorithm each task needs.

1. Is any test score below 60?
2. What was the coldest temperature this week?
3. How many numbers from 1 to 1000 are multiples of 7?
4. What do the digits of 4097 add up to?
5. If you roll two dice, how often do they add up to 7?
6. Every one of these algorithms needs a variable declared **before** the loop. Why can't you declare `sum` inside the loop?

## Level 1: Sum, Average, Min, Max (2.9)

Predict all four lines.

```java
int sum = 0;
int count = 0;
for (int i = 1; i <= 4; i++) {
    sum += i * i;
    count++;
}
System.out.println(sum);
System.out.println(sum / count);
System.out.println((double) sum / count);
System.out.println((double) (sum / count));
```

Lines 3 and 4 both have a cast. Why do they print different things?

**What goes wrong?** This code should print the warmest of five temperatures.

```java
int max = 0;
for (int i = 1; i <= 5; i++) {
    int temp = i * 3 - 20;
    if (temp > max) {
        max = temp;
    }
}
System.out.println("Warmest: " + max);
```

1. Write down the five temperatures. What *should* it print? What does it print?
2. Fix it two ways:
   - (a) Start `max` at `Integer.MIN_VALUE`.
   - (b) Start `max` at the **first** temperature, and loop over the rest.
3. To find the **coldest** temperature, what should `min` start at? Why is `0` just as bad?
4. Change the loop in fix (a) so it runs zero times. What prints? Is that a good answer?

## Level 2: Some or All? (2.9)

A number is prime when **no** number from 2 to n - 1 divides it evenly. That's an "all" check: every possible divisor has to fail. Here are four versions. Only the loop body is different.

```java
// Version A
public static boolean isPrime(int n) {
    for (int d = 2; d < n; d++) {
        if (n % d == 0) {
            return false;
        }
    }
    return true;
}

// Version B
public static boolean isPrime(int n) {
    for (int d = 2; d < n; d++) {
        if (n % d == 0) {
            return false;
        } else {
            return true;
        }
    }
    return true;
}

// Version C
public static boolean isPrime(int n) {
    boolean prime = true;
    for (int d = 2; d < n; d++) {
        if (n % d == 0) {
            prime = false;
        }
    }
    return prime;
}

// Version D
public static boolean isPrime(int n) {
    boolean prime = true;
    for (int d = 2; d < n; d++) {
        if (n % d == 0) {
            prime = false;
        } else {
            prime = true;
        }
    }
    return prime;
}
```

| Version | `isPrime(7)` | `isPrime(8)` | `isPrime(9)` | `isPrime(2)` |
|---|---|---|---|---|
| A | | | | |
| B | | | | |
| C | | | | |
| D | | | | |

1. Which versions are correct?
2. Version B is really checking something much simpler than "is n prime?" What?
3. In Version D, which value of `d` decides the answer?
4. A and C give the same answers. Which one does less work for `isPrime(1000)`? Why?
5. **Does it compile?** Delete the last `return true;` from Version B. Every path through the loop returns something, so why does Java complain?
6. Now write the opposite, a "some" check: `boolean hasDivisor(int n)` returns `true` if **any** number from 2 to n - 1 divides `n`. Where does the early `return` go now, and what does it return?

**The rule:** In an "all" check, you can return `false` as soon as one value fails, but you can only return `true` **after** the loop. A "some" check is the opposite.

## Level 3: Digits and Divisibility (2.9, uses 1.8 and 1.10)

**Trace it.** Fill in one row per pass through the loop.

```java
int n = 4097;
int sum = 0;
while (n > 0) {
    sum += n % 10;
    n = n / 10;
}
```

| Pass | `n % 10` | `sum` after | `n` after |
|---|---|---|---|
| 1 | | | |
| 2 | | | |
| 3 | | | |
| 4 | | | |

- In what order do the digits come out?
- What would `sum` be if `n` started at `-4097`? Why?

**Write it.** Make a new file `NumberTools.java` with a class `NumberTools` that holds only `static` methods, like `Conversions` from Lesson 4 of Unit 1. Then, in a **different** class with a `main` method, test every row of the table.

| Method | Example call | Expected |
|---|---|---|
| `int sumDigits(int n)` | `NumberTools.sumDigits(4097)` | `20` |
| | `NumberTools.sumDigits(-4097)` | `20` (use a Math method) |
| `int countEvenDigits(int n)` | `NumberTools.countEvenDigits(40213)` | `3` |
| | `NumberTools.countEvenDigits(0)` | `1` (careful!) |
| `int largestDigit(int n)` | `NumberTools.largestDigit(58291)` | `9` |
| `int countMultiples(int lo, int hi, int k)` | `NumberTools.countMultiples(1, 100, 7)` | `14` |
| | `NumberTools.countMultiples(10, 20, 5)` | `3` |
| `boolean isPrime(int n)` | `NumberTools.isPrime(97)` | `true` |
| | `NumberTools.isPrime(91)` | `false` |
| | `NumberTools.isPrime(1)` | `false` |
| `int gcd(int a, int b)` | `NumberTools.gcd(48, 18)` | `6` |
| | `NumberTools.gcd(17, 5)` | `1` |

- `largestDigit`: what should `max` start at? Think about Level 1.
- `isPrime`: only check divisors up to `Math.sqrt(n)`. If `n` has a divisor bigger than its square root, why must it also have one smaller?
- `gcd`: use repeated subtraction. While `a` and `b` are different, subtract the smaller one from the larger one. When they match, that's the gcd. (Precondition: `a > 0` and `b > 0`.)

**Time it.** `Integer.MAX_VALUE` happens to be prime. Call `isPrime(Integer.MAX_VALUE)` with your square root version, then with Version A from Level 2. How much longer does Version A take?

**Challenge:** Euclid's algorithm does many subtractions at once with `%`. Replace `a` and `b` with `b` and `a % b` until `b` is 0. Then `a` is the gcd. Write `gcdEuclid` and check that it agrees with `gcd`.

## Level 4: Random Trials (2.9, uses 1.13 and 1.14)

Use the `Die` class from Unit 1, Lesson 5 (`activities/_1/_5/UsingObjects.md`). Paste it into a file called `Die.java` in your folder. Don't change it.

1. Make two `Die` objects. Roll both 100,000 times and count how often they add up to 7.
   - Predict what `System.out.println(count / 100000);` prints. Then run it. Why?
   - Print the fraction correctly. Compare it to `1.0 / 6`.
   - Run your program three times. Why does the answer change a little each time? Why is it always close to 1/6?
2. Make four `Die` objects. Roll all four 100,000 times and find:
   - How often **at least one** of them is a 6. Compare to the exact answer, `1 - Math.pow(5.0 / 6, 4)`.
   - How often **all four** show the same number. Compare to `6 / Math.pow(6, 4)`.
   - Which one is a "some" check and which is an "all" check? Write each one as a single `if` with `||` or `&&`.

## Level 5: Test Score Report (2.9, uses 1.4 and 2.7)

Write `ScoreReport.java`. Use a `Scanner` to read test scores until the user enters `-1`. Then print a report. Your program should run like this:

```
Score (-1 to stop): 88
Score (-1 to stop): 95
Score (-1 to stop): 72
Score (-1 to stop): 100
Score (-1 to stop): 59
Score (-1 to stop): -1
Scores: 5
Highest: 100
Lowest: 59
Average: 82.8
A's (90+): 2
Everyone passed: false
```

- Round the average to **one** decimal place with `Math.round`. (What do you multiply by first? What do you divide by after, and why must it be a double?)
- "Everyone passed" means every score is at least 60. Use a `boolean` flag. Why can't you `return` early here like in Level 2?
- Make sure `-1` is never counted as a score, and never becomes the lowest score.
- If the first thing the user enters is `-1`, print `No scores.` instead of the report. What would go wrong if you didn't check?
