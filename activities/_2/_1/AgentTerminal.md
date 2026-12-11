# Unit 1 Review: The Field Agent Terminal

**Unit 2, Lesson 1** | Review of Topics 1.1–1.15 | No new content today

**References:** Java Quick Reference (Math, String, Scanner)

You've been recruited. Your job today is to build the terminal that field agents log in to. It reads their info, decodes a secret message, finds the nearest safehouse, buys gear and rolls for the mission. It's one program that takes the whole period, and it uses everything from Unit 1.

**Rule for today:** Build it one piece at a time. After each piece, run it and check it against the examples before you move on.

---

## What You'll Use

| Unit 1 skill | Where it shows up |
|---|---|
| Variables, `int` vs. `double`, integer division, `%`, casting | `clearance`, `decode`, the safehouse coordinates |
| Scanner (`nextLine`, `nextInt`, `nextDouble`) and the leftover Enter | the whole terminal |
| Math (`sqrt`, `pow`, `round`, `min`) | `distance`, `round`, `clearance` |
| Writing a class of `static` methods, overloading, preconditions | `AgentTools` |
| Creating objects and calling instance methods | `BankAccount`, `Die`, `Point` |
| Objects as parameters (references) | `buy`, `missionRoll` |
| String methods, `equals` vs. `==`, building a new String | `codename`, `decode`, logging in |

## Setup

You need four files in the same folder:

1. `BankAccount.java` and `Die.java` from Unit 1, Lesson 5. Copy them in. Don't change them.
2. `AgentTools.java`: a class of `static` methods only, like `Math`. You write this.
3. `AgentTerminal.java`: the `main` method that runs the terminal. You write this. It should call your tools with the class name, like `AgentTools.decode(...)`.

You'll also use Java's `Point` class (`import java.awt.Point;`).

---

## Part 1: AgentTools

Write each method in `AgentTools`. Test each one from a `main` before you write the next one.

**`public static String codename(String fullName)`**

A codename is the first letter of the first name, then the first 3 letters of the last name, then the number of letters in the full name (don't count the space).

- Precondition: `fullName` has exactly one space, and the last name has at least 3 letters.

**`public static int clearance(int years)`**

Agents start at clearance level 1 and go up one level for every 3 full years of service. The highest level is 5. Use integer division, and use a `Math` method for the cap instead of an `if`.

**`public static String decode(String message, int shift)`**

Secret messages use a shift cipher. Every capital letter was moved **forward** `shift` places in the alphabet, wrapping from `Z` back to `A`. To decode, move each capital letter **back** `shift` places. Anything that isn't a capital letter (spaces, punctuation, lowercase letters) stays the same.

- Precondition: `shift >= 0`. It can be bigger than 26.
- Use this String to find each letter's position: `"ABCDEFGHIJKLMNOPQRSTUVWXYZ"`.
- Going back from `A` has to wrap around to `Z`. Think about what `%` does with a negative number. You saw this in Change of Base.

**`public static double distance(int x1, int y1, int x2, int y2)`**

The straight-line distance between two points: the square root of (x2 − x1)² + (y2 − y1)². Use `Math.sqrt` and `Math.pow`.

**`public static double round(double x, int places)`** and **`public static int round(double x)`**

Two **overloads**. The first rounds to that many decimal places. The second rounds to the nearest whole number. Use `Math.round`.

**`public static boolean buy(BankAccount budget, double price)`**

If the account has at least `price`, withdraw it and return `true`. Otherwise, don't change anything and return `false`.

**`public static int missionRoll(Die die, int bonus)`**

Roll the die you're given and return the roll plus the bonus.

### Test Calls

| Call | Expected |
|---|---|
| `AgentTools.codename("Ada Lovelace")` | `ALov11` |
| `AgentTools.codename("Alan Turing")` | `ATur10` |
| `AgentTools.clearance(0)` | `1` |
| `AgentTools.clearance(7)` | `3` |
| `AgentTools.clearance(9)` | `4` |
| `AgentTools.clearance(40)` | `5` |
| `AgentTools.decode("KHOOR, DJHQW!", 3)` | `HELLO, AGENT!` |
| `AgentTools.decode("ABC", 1)` | `ZAB` |
| `AgentTools.decode("ABC", 27)` | `ZAB` |
| `AgentTools.decode("Hi", 5)` | `Ci` |
| `AgentTools.distance(0, 0, 3, 4)` | `5.0` |
| `AgentTools.distance(2, 3, 4, 10)` | `7.280109889280518` |
| `AgentTools.round(7.280109889280518, 1)` | `7.3` |
| `AgentTools.round(3.14159, 3)` | `3.142` |
| `AgentTools.round(7.5)` | `8` |

**Test the objects.** Run this and check that it prints `true 379.5`, then `false 379.5`.

```java
BankAccount budget = new BankAccount("ALov11", 500.0);
System.out.println(AgentTools.buy(budget, 120.5) + " " + budget.getBalance());
System.out.println(AgentTools.buy(budget, 450.0) + " " + budget.getBalance());
```

Then make a `Die`, pass it to `missionRoll` with a bonus of 10, and check that the result is exactly 10 more than the die's `getValue()` **after** the call. Why does the die in `main` know what was rolled inside `missionRoll`?

---

## Part 2: The Terminal

Write `main` in `AgentTerminal` so that it matches this sample run. The user's typing is shown after each prompt. Your output should match exactly, except for the die roll.

```
=== FIELD AGENT TERMINAL ===
Full name: Ada Lovelace
Years of service: 7
Your codename is ALov11. Clearance level 3.
Confirm codename: Ada
Incorrect. Confirm codename: ALov11
Welcome, Agent ALov11.

--- INCOMING MESSAGE ---
Encoded message: KHOOR, DJHQW!
Shift: 3
Decoded: HELLO, AGENT!

--- NAVIGATION ---
Your x: 2
Your y: 3
Safehouse North (4, 10): 7.3 km
Safehouse East (9, 2): 7.1 km
Safehouse South (-1, -5): 8.5 km
Nearest: Safehouse East, about 7 km

--- GEAR ---
Budget: $500.0
Item (or done): grappling hook
Price: 120.50
Bought grappling hook. Remaining: $379.5
Item (or done): jetpack
Price: 450
Can't afford jetpack.
Item (or done): smoke pellets
Price: 35.25
Bought smoke pellets. Remaining: $344.25
Item (or done): done

--- MISSION ---
Roll: 14 + 2 = 16
MISSION SUCCESS
Report: Agent ALov11 used 2 items and has $344.25 left.
```

The rules behind the sample run:

- **Login.** Keep asking until the agent types their codename exactly. Compare Strings the right way.
- **Navigation.** The three safehouses are `Point` objects at (4, 10), (9, 2) and (−1, −5). Find at least one distance with your `AgentTools.distance` and at least one with `Point`'s own `distance` method. (`getX()` returns a `double`. What do you need to do before passing it to `distance`?) Print each distance rounded to 1 place, then name the nearest one, rounded to a whole number.
- **Gear.** The budget is a `BankAccount` owned by the codename. It starts with $100 for each clearance level plus $200. Keep reading items until the agent types `done`. Use `buy` for every item.
- **Mission.** Roll a 20-sided `Die` with `missionRoll`. The bonus is the clearance level minus 1. A total of 12 or more is a success. Print the die's value, the bonus and the total. Then print the report, using `getOwner()` for the agent's name.

## Suggested Order

1. `codename` and `clearance`, then the login section.
2. `decode`, then the message section.
3. `distance` and both `round` methods, then navigation.
4. `buy`, then the gear loop.
5. `missionRoll` and the report.

Run the program after each step. Don't write the whole thing and then run it.

## Before You Call It Done

Answer these in a comment at the top of `AgentTerminal.java`:

1. Your program reads a number with `nextInt`, then reads a line with `nextLine`. What goes wrong if you don't do anything about it, and how did you fix it?
2. Why does the login loop need `equals` instead of `==`? What would happen with `==`?
3. Why does `buy` change the `BankAccount` in `main`, even though Java uses call by value?
4. `decode("ABC", 27)` gives the same answer as `decode("ABC", 1)`. Why?
5. What happens if someone types `Cher` as their full name? Whose fault is it: the method's or the caller's?

## If You Finish Early

- Write `public static String encode(String message, int shift)` as **one line** that calls `decode`. Check that `decode(encode(m, s), s)` gives back `m`.
- Add a 4th safehouse that the agent types in.
- Let the agent retry a failed mission once, but it costs $50 from the budget, and only if they can afford it.
