package demos._2._3;

// Unit 2, Lesson 3 - Demo B: Multiway Selection with else if (Topic 2.4)
// In an else-if chain, Java checks the conditions from top to bottom and runs the FIRST one that's true.

public class ElseIfChains {

    public static void main(String[] args) {

        // ================= MULTIWAY SELECTION =================
        System.out.println(letterGrade(95));   // A
        System.out.println(letterGrade(90));   // A   (90 >= 90, so the boundary goes to A)
        System.out.println(letterGrade(85));   // B
        System.out.println(letterGrade(72));   // C
        System.out.println(letterGrade(40));   // F
        System.out.println();

        // ================= ORDER MATTERS =================
        // Same conditions, wrong order. 95 >= 60 is true, so it stops at D.
        System.out.println(badLetterGrade(95));   // D
        System.out.println(badLetterGrade(85));   // D
        System.out.println(badLetterGrade(40));   // F
        // Rule: when the conditions overlap, put the most specific (hardest to reach) one first.
        System.out.println();

        // ================= SEPARATE ifs vs. AN else-if CHAIN =================
        // Separate ifs: EVERY true condition runs.
        int n = 30;
        if (n % 2 == 0) {
            System.out.print("two ");
        }
        if (n % 3 == 0) {
            System.out.print("three ");
        }
        if (n % 5 == 0) {
            System.out.print("five ");
        }
        System.out.println();   // two three five

        // else if: only the FIRST true condition runs.
        if (n % 2 == 0) {
            System.out.print("two ");
        } else if (n % 3 == 0) {
            System.out.print("three ");
        } else if (n % 5 == 0) {
            System.out.print("five ");
        }
        System.out.println();   // two
        System.out.println();

        // ================= A CHANGED VARIABLE =================
        // Separate ifs check the NEW value of x. This one prints AB.
        int x = 12;
        if (x > 10) {
            x = x - 10;
            System.out.print("A");
        }
        if (x < 5) {
            System.out.print("B");
        }
        System.out.println(" x = " + x);   // AB x = 2

        // With else if, the second check is skipped once the first one runs.
        x = 12;
        if (x > 10) {
            x = x - 10;
            System.out.print("A");
        } else if (x < 5) {
            System.out.print("B");
        }
        System.out.println(" x = " + x);   // A x = 2
        System.out.println();

        // ================= NO FINAL else =================
        // Without a final else, it's possible that NO branch runs.
        int temp = 70;
        if (temp > 85) {
            System.out.println("hot");
        } else if (temp < 50) {
            System.out.println("cold");
        }
        System.out.println("temp checked");   // temp checked   (nothing else printed)
    }

    public static String letterGrade(int score) {
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    // BUG: the least specific condition is first, so it catches everything 60 and up
    public static String badLetterGrade(int score) {
        if (score >= 60) {
            return "D";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 90) {
            return "A";
        } else {
            return "F";
        }
    }
}
