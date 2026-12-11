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

