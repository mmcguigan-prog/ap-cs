# LeetCode-Style Challenges

**Unit 1, Lesson 5** | Uses: creating objects, calling instance methods, reading an API

This problem is written like the ones on LeetCode. It gives you a **method signature** and asks you to write the body, which is also how the AP exam's free-response questions work. Today's problem hands you a class, and you have to solve it using only **its** methods.

How to read each problem:
- **Examples** show an input and the exact output your method should return.
- **Constraints** tell you what inputs you'll get. You don't need to handle anything outside them, but you do need to handle everything inside them.
- **Follow-up** is an optional harder version.

There's no auto-grader. Put your method in a class and call every example from `main`:

```java
int[] commands = {0, 0, 1, 1, 0, 0};
System.out.println(staysNearby(commands));   // should print true
```

---

## 1. Robot Stays Nearby

**Difficulty: Medium**

A robot starts at (0, 0) facing north. It follows a list of commands, then **repeats the same list forever**. Return `true` if the robot always stays within some distance of where it started, and `false` if it eventually wanders away forever.

The commands are ints: `0` means move forward one step, `1` means turn left, and `2` means turn right. Make a file `Robot.java` and paste in this class. You may only use its public methods:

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

```java
public static boolean staysNearby(int[] commands)
```

**Example 1:**
```
Input:  commands = [0, 0, 1, 1, 0, 0]
Output: true
Explanation: Forward 2, turn around, back 2. It's home after every pass.
```

**Example 2:**
```
Input:  commands = [0, 0]
Output: false
Explanation: It walks north forever.
```

**Example 3:**
```
Input:  commands = [0, 1]
Output: true
Explanation: Forward, turn left, repeated: it walks in a small square forever.
```

**Example 4:**
```
Input:  commands = [0, 2, 0, 1]
Output: false
Explanation: After one pass it's at (1, 1) facing north again, so it drifts northeast forever.
```

**Example 5:**
```
Input:  commands = [1, 1]
Output: true
Explanation: It just spins in place.
```

**Constraints:**
- `1 <= commands.length <= 100`
- Every command is `0`, `1`, or `2`.

**Hints:**
- You can't actually run the commands forever. Try running them **4 times** and see where the robot ends up. Why 4? (Think about what happens to the direction it's facing.)
- Make a `new Robot()` inside your method, so each call starts fresh.

**Follow-up:** Solve it with only **one** pass through the commands. You'll need `facingNorth()`. What does it tell you if the robot isn't facing north after one pass?
