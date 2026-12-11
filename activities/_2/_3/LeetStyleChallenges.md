# LeetCode-Style Challenges

**Unit 2, Lesson 3** | Uses: `if` / `else if` / `else`, `&&` and `||`, int overflow, casting

## 1. Categorize the Box

**Difficulty: Easy (with a trap)**

A shipping company sorts boxes before loading them onto trucks. Each box has a length, width and height (in centimeters) and a mass (in kilograms).

- A box is **Bulky** if **any** of its dimensions is 10,000 or more, **or** its volume (length × width × height) is 1,000,000,000 or more.
- A box is **Heavy** if its mass is 100 or more.

Write this method:

```java
public static String categorizeBox(int length, int width, int height, int mass)
```

Return:
- `"Both"` if the box is Bulky and Heavy
- `"Bulky"` if it's Bulky but not Heavy
- `"Heavy"` if it's Heavy but not Bulky
- `"Neither"` if it's neither one

**Don't use `long`.** Every value fits in an `int`, but the volume might not.

**Example 1:**
```
Input:  length = 1000, width = 35, height = 700, mass = 300
Output: "Heavy"
Explanation: No dimension is 10,000 or more. The volume is 24,500,000, which is under 1,000,000,000.
             So it isn't Bulky. The mass is at least 100, so it's Heavy.
```

**Example 2:**
```
Input:  length = 200, width = 50, height = 800, mass = 50
Output: "Neither"
Explanation: The volume is 8,000,000 and the mass is 50. It's neither Bulky nor Heavy.
```

**Example 3:**
```
Input:  length = 10000, width = 1, height = 1, mass = 5
Output: "Bulky"
Explanation: The volume is only 10,000, but the length is 10,000, so it's Bulky.
```

**Example 4:**
```
Input:  length = 1000, width = 1000, height = 1000, mass = 100
Output: "Both"
Explanation: The volume is exactly 1,000,000,000 and the mass is exactly 100. Both cutoffs include the boundary.
```

**Example 5:**
```
Input:  length = 2000, width = 2000, height = 2000, mass = 50
Output: "Bulky"
Explanation: The volume is 8,000,000,000, so it's Bulky.
             But in int math, 2000 * 2000 * 2000 is -589934592. A solution that stores the volume
             in an int thinks the box is tiny and returns "Neither".
```

**Example 6:**
```
Input:  length = 5000, width = 1000, height = 900, mass = 100
Output: "Both"
Explanation: The volume is 4,500,000,000. In int math, 5000 * 1000 * 900 is 205032704. That's positive,
             so it looks fine, but it's under 1,000,000,000. An int solution returns "Heavy".
```

**Constraints:**
- `1 <= length, width, height <= 100000`
- `1 <= mass <= 1000`

**Hints:**
- `Integer.MAX_VALUE` is 2,147,483,647. How big can the volume get?
- `(double) (length * width * height)` still gives the wrong answer for Example 5. Why? Where does the cast need to go?
- Work out `bulky` and `heavy` as two `boolean` variables first. Then the four answers are one `if` / `else if` chain.

**Follow-up:** Solve it with **only int math**: no `double` and no `long`. Here's a start: check the three dimensions first. If none of them is 10,000 or more, then `width * height` is small enough to fit in an int. Now you need to decide whether `length * (width * height)` is at least 1,000,000,000 **without multiplying**.

Careful: `width * height >= 1000000000 / length` looks right, but integer division rounds down. Show that it gives the wrong answer for `length = 9999, width = 730, height = 137` (the real volume is 999,999,990), then fix it.
