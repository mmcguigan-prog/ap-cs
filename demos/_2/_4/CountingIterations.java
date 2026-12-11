package demos._2._4;

// Unit 2, Lesson 4 - Demo C: Counting Iterations and Off-by-One (Topics 2.7, 2.8)
// "How many times does the body run?" is one of the most common AP questions.

public class CountingIterations {

    public static void main(String[] args) {

        // ================= COUNT IT WITH A COUNTER =================
        // When you're not sure, add count++ to the body and print count afterwards
        int count = 0;
        for (int i = 0; i < 10; i++) {
            count++;
        }
        System.out.println("i = 0; i < 10    -> " + count);     // 10

        count = 0;
        for (int i = 1; i <= 10; i++) {
            count++;
        }
        System.out.println("i = 1; i <= 10   -> " + count);     // 10

        count = 0;
        for (int i = 0; i <= 10; i++) {
            count++;
        }
        System.out.println("i = 0; i <= 10   -> " + count);     // 11  (off by one!)

        // ================= THE FORMULAS =================
        // for (int i = a; i < b; i++)    runs b - a times
        // for (int i = a; i <= b; i++)   runs b - a + 1 times
        count = 0;
        for (int i = 3; i <= 17; i++) {
            count++;
        }
        System.out.println("i = 3; i <= 17   -> " + count);     // 15 = 17 - 3 + 1

        // Steps bigger than 1: list the values. 0, 3, 6, 9, 12, 15, 18
        count = 0;
        for (int i = 0; i < 20; i += 3) {
            count++;
        }
        System.out.println("i = 0; i < 20; i += 3 -> " + count);  // 7

        // ================= ZERO TIMES =================
        count = 0;
        for (int i = 5; i < 5; i++) {
            count++;
        }
        System.out.println("i = 5; i < 5     -> " + count);     // 0, and that's not an error

        // ================= OFF-BY-ONE WITH STRINGS =================
        String word = "loop";
        for (int i = 0; i < word.length(); i++) {
            System.out.print(word.substring(i, i + 1) + " ");
        }
        System.out.println();                                    // l o o p
        // for (int i = 0; i <= word.length(); i++)              // crashes: StringIndexOutOfBoundsException
        //                                                       // when i is 4, substring(4, 5) goes past the end
        for (int i = 1; i < word.length(); i++) {
            System.out.print(word.substring(i, i + 1) + " ");
        }
        System.out.println();                                    // o o p   (starting at 1 skips the first letter)

        // ================= COUNTING RANDOM TRIALS =================
        // How many rolls until a 6? It changes every time, so a while loop fits.
        System.out.println("rolls until a 6: " + rollsUntilSix());   // changes every run

        // Do it many times and average. A for loop fits, because we know how many trials.
        int trials = 100000;
        int totalRolls = 0;
        for (int t = 0; t < trials; t++) {
            totalRolls += rollsUntilSix();
        }
        System.out.println("average: " + (double) totalRolls / trials);   // close to 6.0
        System.out.println("int division: " + totalRolls / trials);       // 5 or 6, the decimal is chopped off
    }

    public static int rollsUntilSix() {
        int rolls = 0;
        int roll = 0;
        while (roll != 6) {
            roll = (int) (Math.random() * 6) + 1;
            rolls++;
        }
        return rolls;
    }
}
