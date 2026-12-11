# LeetCode-Style Challenges

**Unit 1, Lesson 5** | Uses: creating objects, calling instance methods, reading an API


## 1. Robot Stays Nearby

**Difficulty: Medium**

A robot lives on a grid that goes on forever in every direction. It starts at (0, 0) facing north. As on a graph, `x` grows to the east (right) and `y` grows to the north (up).

The robot gets a list of commands. Each command is an int:

| Command | What the robot does |
|---|---|
| `0` | Moves forward one square in the direction it's facing |
| `1` | Turns left 90° **without moving** |
| `2` | Turns right 90° **without moving** |

The robot runs through the whole list once. We'll call that **one pass**. Then it starts again at the beginning of the list, from wherever it ended up and facing whichever way it was facing. It **repeats the same list forever**.

Some robots keep coming back near (0, 0), even if they don't land exactly on it. Others drift farther away with every pass and never come back. Return `true` if the robot **stays nearby**: there's some distance it never goes past, no matter how long it runs. Return `false` if it **wanders away forever**.

Make a file `Robot.java` and paste in this class. Don't change it. Your method can only use the robot through its **public** methods: the constructor, `forward`, `turnLeft`, `turnRight`, `getX`, `getY` and `facingNorth`.

```java
public class Robot {

    private int x;
    private int y;
    private int direction;   // 0 = north, 1 = east, 2 = south, 3 = west

    public Robot() {
        x = 0;
        y = 0;
        direction = 0;
    }

    public void forward() {
        if (direction == 0) {
            y++;
        } else if (direction == 1) {
            x++;
        } else if (direction == 2) {
            y--;
        } else {
            x--;
        }
    }

    public void turnLeft() {
        direction = (direction + 3) % 4;
    }

    public void turnRight() {
        direction = (direction + 1) % 4;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean facingNorth() {
        return direction == 0;
    }
}
```

In another class, write this method:

```java
public static boolean staysNearby(int[] commands)
```

The method gets the commands as an array. `commands[0]` is the first command, `commands.length` is how many there are, and a `for` loop can go through them in order.

**Example 1:**
```
Input:  commands = [0, 0, 1, 1, 0, 0]
Output: true
Explanation: Forward 2 to (0, 2). Two left turns make it face south.
             Forward 2 back to (0, 0). Every pass ends at home, so it never gets far.
```

**Example 2:**
```
Input:  commands = [0, 0]
Output: false
Explanation: Each pass moves it 2 squares north, and it never turns.
             After 1 pass it's at (0, 2), after 10 passes (0, 20), after 1000 passes (0, 2000).
```

**Example 3:**
```
Input:  commands = [0, 1]
Output: true
Explanation: After pass 1: (0, 1) facing west.
             After pass 2: (-1, 1) facing south.
             After pass 3: (-1, 0) facing east.
             After pass 4: (0, 0) facing north, which is exactly where it started.
             It walks the same small square forever.
```

**Example 4:**
```
Input:  commands = [0, 2, 0, 1]
Output: false
Explanation: Forward to (0, 1), turn right to face east, forward to (1, 1), turn left to face north.
             It ends the pass facing north again, the same way it started.
             Every pass adds the same (+1, +1), so it drifts northeast forever.
```

**Example 5:**
```
Input:  commands = [1, 1]
Output: true
Explanation: It turns around and around but never moves forward, so it stays at (0, 0).
```

**Constraints:**
- `1 <= commands.length <= 100`
- Every command is `0`, `1`, or `2`.

**Hints:**
- You can't actually run the commands forever. Try running them **4 times** and see where the robot ends up. Why 4? (Think about what happens to the direction it's facing.)
- Make a `new Robot()` inside your method, so each call starts fresh.

**Follow-up:** Solve it with only **one** pass through the commands. You'll need `facingNorth()`. What does it tell you if the robot isn't facing north after one pass?


## 2. The Bank of Opposite Town

**Difficulty: Medium**

In Opposite Town, everything at the bank is backwards. Read these rules carefully. Every one of them matters.

- **Amounts are written backwards.** A slip that says `120` is really for `21`, because 120 backwards is 021. A slip that says `305` is really for `503`. A slip that says `7` is just `7`.
- **Slip names are backwards too.** A **deposit** slip takes money **out** of the account. A **withdraw** slip puts money **in**.
- **The sign tells you the slip type, not the direction.** A positive number is a deposit slip and a negative number is a withdraw slip. The sign stays where it is when you read the amount backwards, so `-120` is a withdraw slip for `21`, which means 21 goes **in**.
- **The starting balance is also written backwards.** An account opened with `100` really starts with `1`.
- **There's no overdraft.** Balances can go negative, and the bank doesn't mind.

Use the `BankAccount` class from today's activity. In a class called `OppositeBank`, write **two overloaded methods** that return the account's final balance after every slip:

```java
public static double finalBalance(int[] slips)                 // account opened with no starting money
public static double finalBalance(int startSlip, int[] slips)  // account opened with startSlip (written backwards)
```

Rules for your code:
- Each method must make a `new BankAccount`, using the constructor that fits. The owner's name can be anything.
- Change the balance **only** with `deposit` and `withdraw`, and read it **only** with `getBalance`.

**Example 1:**
```
Input:  startSlip = 12, slips = [-40, 21]
Output: 13.0
Explanation: Start with 21 (12 backwards).
             -40 is a withdraw slip for 4, so 4 goes in: 25.
             21 is a deposit slip for 12, so 12 comes out: 13.
```

**Example 2:**
```
Input:  slips = [50, -30]
Output: -2.0
Explanation: Start with 0.
             50 is a deposit slip for 5, so 5 comes out: -5.
             -30 is a withdraw slip for 3, so 3 goes in: -2.
```

**Example 3:**
```
Input:  startSlip = 100, slips = []
Output: 1.0
Explanation: 100 backwards is 001, which is 1. There are no slips.
```

**Example 4:**
```
Input:  startSlip = 907, slips = [-1000, 9]
Output: 701.0
Explanation: Start with 709. Withdraw slip for 1 (0001): 710. Deposit slip for 9: 701.
```

**Example 5:**
```
Input:  slips = [-7, 0, 80]
Output: -1.0
Explanation: 7 goes in, a deposit slip for 0 does nothing, and 8 comes out.
```

**Constraints:**
- `0 <= startSlip <= 1,000,000`
- `0 <= slips.length <= 100`
- `-1,000,000 <= slips[i] <= 1,000,000`

**Hints:**
- Before you write any code, work Example 4 by hand. If you get 701, you understand the rules.
- Write a third method, `reverse(int num)`, that reads a number backwards. You took numbers apart digit by digit with `%` and `/` in Change of Base.
- What should `reverse` do with a negative number? You get to decide, as long as `finalBalance` uses it correctly.

**Follow-up:** Suppose slips could be as large as `Integer.MAX_VALUE`. Find a slip that breaks your `reverse` method, explain what goes wrong, and fix it.
