package demos._2._3;

// Unit 2, Lesson 3 - Demo C: Nested if Statements (Topic 2.4)
// An if inside another if. The inner condition is only checked when the outer one is true.

public class NestedIfs {

    public static void main(String[] args) {

        // ================= NESTED if =================
        System.out.println(ticket(10, false));   // child
        System.out.println(ticket(30, true));    // student
        System.out.println(ticket(30, false));   // adult
        System.out.println();

        // ================= NESTED if == ONE if WITH && =================
        // When the inner if has no else, these two do the same thing.
        int a = 4;
        int b = 9;
        if (a > 0) {
            if (b > 0) {
                System.out.println("nested: both positive");   // nested: both positive
            }
        }
        if (a > 0 && b > 0) {
            System.out.println("&&: both positive");           // &&: both positive
        }
        System.out.println();

        // But once there's an else, they are NOT the same.
        a = -1;
        if (a > 0) {
            if (b > 0) {
                System.out.println("nested: yes");
            } else {
                System.out.println("nested: no");
            }
        }
        // (nothing printed: the outer if was false, so we never reached the inner else)
        if (a > 0 && b > 0) {
            System.out.println("&&: yes");
        } else {
            System.out.println("&&: no");    // &&: no
        }
        System.out.println();

        // ================= DANGLING else =================
        // An else belongs to the CLOSEST if above it that doesn't already have an else.
        // The indentation says the else goes with (x > 0). Java says it goes with (y > 0).
        int x = -5;
        int y = 3;
        if (x > 0)
            if (y > 0)
                System.out.println("both positive");
        else
            System.out.println("x is not positive");   // (nothing prints!)
        System.out.println("after dangling else");      // after dangling else

        // The fix: braces make the else go where you meant
        if (x > 0) {
            if (y > 0) {
                System.out.println("both positive");
            }
        } else {
            System.out.println("x is not positive");   // x is not positive
        }
        System.out.println();

        // ================= WHICH INPUTS REACH EACH LINE? =================
        for (int n = -2; n <= 25; n += 9) {
            System.out.println(n + " -> " + region(n));
        }
        // -2 -> D
        // 7 -> C
        // 16 -> A
        // 25 -> B
    }

    // Under 13: child. Otherwise, students pay less than adults.
    public static String ticket(int age, boolean student) {
        if (age < 13) {
            return "child";
        } else {
            if (student) {
                return "student";
            } else {
                return "adult";
            }
        }
    }

    // A: 10 < n < 20   B: n >= 20   C: 0 < n <= 10   D: n <= 0
    public static String region(int n) {
        if (n > 10) {
            if (n < 20) {
                return "A";
            } else {
                return "B";
            }
        } else if (n > 0) {
            return "C";
        } else {
            return "D";
        }
    }
}
