package demos._2._3;

// Unit 2, Lesson 3 - Demo A: One-Way and Two-Way Selection (Topic 2.3)
// You used if statements in Processing. This demo shows the exact rules and the traps the AP exam loves.

public class OneAndTwoWay {

    public static void main(String[] args) {

        // ================= ONE-WAY SELECTION =================
        // if (condition) { ... }  The block runs only when the condition is true.
        // The condition must be a boolean expression.
        int temp = 95;
        if (temp > 90) {
            System.out.println("Hot day");   // Hot day
        }
        System.out.println("Always prints"); // Always prints
        System.out.println();

        // ================= TWO-WAY SELECTION =================
        // if-else: exactly ONE of the two blocks runs. Never both, never neither.
        int n = 7;
        if (n % 2 == 0) {
            System.out.println(n + " is even");
        } else {
            System.out.println(n + " is odd");   // 7 is odd
        }
        System.out.println();

        // ================= BOOLEAN VARIABLES AS CONDITIONS =================
        boolean raining = false;
        if (raining) {                   // same as (raining == true), but cleaner
            System.out.println("Umbrella");
        } else {
            System.out.println("Sunglasses");   // Sunglasses
        }
        if (!raining) {                  // same as (raining == false)
            System.out.println("No umbrella needed");   // No umbrella needed
        }
        System.out.println();

        // ================= = vs. == =================
        int x = 3;
        // if (x = 5) { }    // won't compile: x = 5 is an int, not a boolean
        // if (x) { }        // won't compile: an int is not a boolean
        // if (0 < x < 10)   // won't compile: 0 < x is a boolean, and you can't do boolean < 10
        if (0 < x && x < 10) {
            System.out.println("x is between 0 and 10");   // x is between 0 and 10
        }

        // With a boolean, = DOES compile, and it's a bug:
        boolean done = false;
        if (done = true) {    // assigns true to done, then the condition is true
            System.out.println("done is now " + done);   // done is now true
        }
        System.out.println();

        // ================= TRAP 1: SEMICOLON AFTER if =================
        // The ; is an empty statement. It IS the body of the if.
        // The block in braces is just a normal block that always runs.
        int y = 2;
        if (y > 5);
        {
            System.out.println("y is big?");   // y is big?   (prints even though y is 2!)
        }
        System.out.println();

        // ================= TRAP 2: MISSING BRACES =================
        // Without braces, only the FIRST statement belongs to the if.
        // Java ignores indentation. Indentation can lie.
        int score = 40;
        if (score >= 50)
            System.out.println("Pass");
            System.out.println("Well done");   // Well done   (not part of the if!)
        System.out.println("End");             // End
        System.out.println();

        // The fix: always use braces
        if (score >= 50) {
            System.out.println("Pass");
            System.out.println("Well done");
        }
        System.out.println("End");             // End
        System.out.println();

        // Missing braces with an else doesn't even compile:
        // if (score >= 50)
        //     System.out.println("Pass");
        //     System.out.println("Well done");
        // else                                 // error: 'else' without 'if'
        //     System.out.println("Try again");

        // ================= SELECTION INSIDE A METHOD =================
        System.out.println(absoluteValue(-8));   // 8
        System.out.println(absoluteValue(8));    // 8
        System.out.println(larger(4, 9));        // 9
    }

    // One-way: only change num when you need to
    public static int absoluteValue(int num) {
        if (num < 0) {
            num = -num;
        }
        return num;
    }

    // Two-way: return from either branch
    public static int larger(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
}
