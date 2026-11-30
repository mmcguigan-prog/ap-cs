# LeetCode-Style Challenges

**Unit 1, Lesson 1** | Uses: loops, conditionals, 1D and 2D arrays, static methods

These problems are written like the ones on LeetCode. Each one gives you a **method signature** and asks you to write the body, which is also how the AP exam's free-response questions work.

How to read each problem:
- **Examples** show an input and the exact output your method should return.
- **Constraints** tell you what inputs you'll get. You don't need to handle anything outside them, but you do need to handle everything inside them.
- **Follow-up** is an optional harder version.

---

## Testing Your Code

Example test in `main`:
```java
int[][] grid = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
printArray(spiralOrder(grid));   // should print [1,2,3,6,9,8,7,4,5]
```

---

## Spiral Order

**Difficulty: Medium**

Given a 2D array `grid`, return all of its values in **spiral order**: start at the top-left corner, go right across the top row, down the right column, left across the bottom row, up the left column, and keep spiraling inward until every value has been visited.

```java
public static int[] spiralOrder(int[][] grid)
```

**Example 1:**
```
Input:  grid = [[1,2,3],
                [4,5,6],
                [7,8,9]]
Output: [1,2,3,6,9,8,7,4,5]
```

**Example 2:**
```
Input:  grid = [[1,2,3,4],
                [5,6,7,8],
                [9,10,11,12]]
Output: [1,2,3,4,8,12,11,10,9,5,6,7]
```

**Example 3:**
```
Input:  grid = [[1],
                [2],
                [3]]
Output: [1,2,3]
Explanation: With one column, the spiral just goes straight down.
```

**Constraints:**
- `1 <= grid.length <= 10`
- `1 <= grid[0].length <= 10`
- Every row has the same length, but the grid does **not** have to be square.

**Follow-up:** Write `public static int[][] spiralFill(int n)`, which does the opposite: build an `n` by `n` grid filled with `1` to `n * n` in spiral order.
