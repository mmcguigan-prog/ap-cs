package demos._2._2;

// Unit 2, Lesson 2 - Demo A: Algorithms and Relational Operators (Topics 2.1, 2.2)
// Every algorithm is built from three pieces: sequencing, selection and repetition.

public class Algorithms {

    public static void main(String[] args) {

        // ================= RELATIONAL OPERATORS =================
        // < <= > >= == != compare two values and give back a boolean
        int x = 7;
        System.out.println(x > 5);     // true
        System.out.println(x <= 5);    // false
        System.out.println(x == 7);    // true   == compares, = assigns
        System.out.println(x != 7);    // false
        System.out.println(x / 2 == 3.5);    // false: 7 / 2 is the int 3
        // boolean bad = 3 < x < 10;   // won't compile: 3 < x is a boolean, and boolean < 10 makes no sense
        // boolean bad2 = "a" < "b";   // won't compile: compare Strings with compareTo
        System.out.println();

        // ================= BOOLEAN VARIABLES =================
        // A boolean expression is a value. You can store it, print it and return it.
        boolean passing = x >= 6;
        System.out.println("passing: " + passing);     // passing: true
        System.out.println(isOdd(x));                  // true
        System.out.println(isOdd(10));                 // false
        System.out.println();

        // ================= AN ALGORITHM IN STEPS =================
        // Problem: how many times can you halve n (with int division) before it reaches 1?
        // 1. Set steps to 0.                         <- sequencing
        // 2. If n is 1, go to step 5.                <- selection
        // 3. Set n to n / 2 and add 1 to steps.      <- sequencing
        // 4. Go back to step 2.                      <- repetition (steps 2-4 repeat)
        // 5. Print steps.
        // The same algorithm in Java:
        int n = 40;
        int steps = 0;
        while (n != 1) {        // selection + repetition: keep going while the answer is "not done"
            n = n / 2;
            steps++;
        }
        System.out.println("steps: " + steps);    // steps: 5   (40, 20, 10, 5, 2, 1)
        System.out.println();

        // ================= ORDER MATTERS =================
        // Same three statements, different order, different result
        int a = 5;
        a = a * 2;
        a = a + 3;
        System.out.println(a);   // 13
        int b = 5;
        b = b + 3;
        b = b * 2;
        System.out.println(b);   // 16
    }

    // A static method can return a boolean expression directly. No if needed.
    public static boolean isOdd(int num) {
        return num % 2 != 0;
    }
}
