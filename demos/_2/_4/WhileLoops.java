package demos._2._4;

import java.util.Scanner;

// Unit 2, Lesson 4 - Demo A: while Loops (Topic 2.7)
// Run this, then click in the TERMINAL and type your answers at the end.

public class WhileLoops {

    public static void main(String[] args) {

        // ================= THE BASIC SHAPE =================
        // 1. start value  2. check the condition  3. run the body  4. update, then back to 2
        int count = 1;
        while (count <= 5) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println();                          // 1 2 3 4 5
        System.out.println("after: " + count);         // 6 (the value that made the condition false)

        // ================= A LOOP THAT NEVER RUNS =================
        // The condition is checked BEFORE the body. False at the start means 0 passes.
        int x = 10;
        while (x < 5) {
            System.out.println("you never see this");
            x++;
        }
        System.out.println("x is still " + x);         // 10

        // ================= UNKNOWN NUMBER OF PASSES =================
        // while fits best when you don't know ahead of time how many passes it takes
        int n = 1000;
        int halvings = 0;
        while (n > 1) {
            n /= 2;              // 500, 250, 125, 62, 31, 15, 7, 3, 1
            halvings++;
        }
        System.out.println("halvings: " + halvings);   // 9

        // Keep going until something random happens
        int flips = 1;
        while (Math.random() >= 0.5) {                 // "tails", flip again
            flips++;
        }
        System.out.println("flips until heads: " + flips);   // changes every run

        // ================= INFINITE LOOPS =================
        // Nothing in the body changes the condition, so it never becomes false:
        // int k = 1;
        // while (k <= 5) {
        //     System.out.println(k);       // prints 1 forever. Press Ctrl+C to stop it.
        // }

        // A semicolon after the condition IS the body (an empty one). Same problem as if (...);
        // while (k <= 5); {
        //     k++;                         // this block is not part of the loop
        // }

        // The update goes the wrong way, or skips over the stopping value:
        // int m = 1;
        // while (m != 6) {
        //     m += 2;                      // 1, 3, 5, 7, ... never equals 6
        // }

        // ================= RETURN INSIDE A LOOP =================
        // return ends the whole method immediately, loop and all
        System.out.println(firstMultiple(14, 5));      // 15
        System.out.println(firstMultiple(20, 5));      // 20

        // ================= INPUT VALIDATION =================
        // Keep asking until the input is good. Read once before the loop, and again at the END of the body.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a test score from 0 to 100: ");
        int score = input.nextInt();
        while (score < 0 || score > 100) {
            System.out.print("Try again. From 0 to 100: ");
            score = input.nextInt();
        }
        System.out.println("Got " + score);

        // ================= SENTINEL LOOP =================
        // A sentinel is a special value that means "stop." It is NOT part of the data.
        int total = 0;
        int howMany = 0;
        System.out.print("Enter a score (-1 to stop): ");
        int value = input.nextInt();
        while (value != -1) {
            total += value;
            howMany++;
            System.out.print("Enter a score (-1 to stop): ");
            value = input.nextInt();          // read the next one LAST, so -1 is checked before it's added
        }
        if (howMany > 0) {
            System.out.println("Average: " + (double) total / howMany);   // cast, or it's int division
        }
        input.close();
    }

    // Returns the first multiple of factor that is at least start
    // Precondition: factor > 0
    public static int firstMultiple(int start, int factor) {
        int n = start;
        while (n < start + factor) {
            if (n % factor == 0) {
                return n;            // leaves the loop AND the method
            }
            n++;
        }
        return -1;   // never happens, but Java can't tell, so without this: "missing return statement"
    }
}
