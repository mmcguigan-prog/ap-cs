package demos._2._7;

// Unit 2, Lesson 7 - Demo A: How Nested Loops Run (Topic 2.11)
// The inner loop runs ALL the way through, every time the outer loop runs once.

public class NestedLoopBasics {

    public static void main(String[] args) {

        // ================= THE INNER LOOP RUNS FULLY =================
        // Like a clock: j is the minute hand, i is the hour hand.
        // j goes 1, 2, 3 for EACH value of i.
        for (int i = 1; i <= 2; i++) {
            System.out.println("outer: i = " + i);
            for (int j = 1; j <= 3; j++) {
                System.out.println("   inner: i = " + i + ", j = " + j);
            }
        }
        // outer: i = 1
        //    inner: i = 1, j = 1
        //    inner: i = 1, j = 2
        //    inner: i = 1, j = 3
        // outer: i = 2
        //    inner: i = 2, j = 1
        //    inner: i = 2, j = 2
        //    inner: i = 2, j = 3
        System.out.println();

        // ================= COUNTING ITERATIONS =================
        // Outer runs 4 times. Inner runs 5 times EACH time. 4 * 5 = 20
        int count = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                count++;
            }
        }
        System.out.println("rectangle: " + count);   // 20

        // When the inner bound depends on i, add up row by row.
        // i = 0: 0 times, i = 1: 1 time, i = 2: 2 times, i = 3: 3 times. 0 + 1 + 2 + 3 = 6
        count = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < i; j++) {
                count++;
            }
        }
        System.out.println("triangle: " + count);    // 6

        // The inner loop can be a while loop. j = 1, 3, 9 then stops (27 is too big): 3 times each
        count = 0;
        for (int i = 0; i < 4; i++) {
            int j = 1;
            while (j < 20) {
                count++;
                j *= 3;
            }
        }
        System.out.println("inner while: " + count); // 12
        System.out.println();

        // ================= BUG: THE INNER VARIABLE ISN'T RESET =================
        // j is declared OUTSIDE the outer loop, so it never goes back to 0.
        // The inner loop only runs during the first outer iteration.
        int j = 0;
        for (int i = 0; i < 3; i++) {
            while (j < 4) {
                System.out.print("#");
                j++;
            }
            System.out.println("|");
        }
        // ####|
        // |
        // |
        // Fix: put "int j = 0;" INSIDE the outer loop, right before the while.
        System.out.println();

        // ================= BUG: THE WRONG VARIABLE IS INCREMENTED =================
        // The inner header says i++ instead of j++. j stays 0, so j < 3 is always true.
        // Infinite loop: it prints 0 0, 1 0, 2 0, 3 0, ... forever.
        // for (int i = 0; i < 3; i++) {
        //     for (int k = 0; k < 3; i++) {
        //         System.out.println(i + " " + k);
        //     }
        // }

        // ================= SCOPE =================
        // The inner variable only exists inside the inner loop.
        for (int i = 0; i < 2; i++) {
            for (int k = 0; k < 2; k++) {
                System.out.print(i + "" + k + " ");
            }
            // System.out.println(k);   // won't compile: k doesn't exist out here
            System.out.println("end of row " + i);   // i still exists here
        }
        // 00 01 end of row 0
        // 10 11 end of row 1
        // for (int i = 0; i < 3; i++) { for (int i = 0; ...   // won't compile: i is already defined
    }
}
