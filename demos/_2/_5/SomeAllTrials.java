package demos._2._5;

// Unit 2, Lesson 5 - Demo C: Some, All, and Random Trials (Topic 2.9)
// "Is there ANY...?" and "Are ALL...?" are the same loop with the returns swapped.

public class SomeAllTrials {

    public static void main(String[] args) {

        // ================= SOME: return true EARLY =================
        System.out.println(hasEvenDigit(1357));   // false
        System.out.println(hasEvenDigit(1387));   // true  stops as soon as it sees the 8
        System.out.println();

        // ================= ALL: return false EARLY =================
        System.out.println(allOddDigits(1357));   // true
        System.out.println(allOddDigits(1387));   // false
        System.out.println();

        // ================= THE BUG: returning true too early =================
        System.out.println(allOddDigitsBug(1387));   // true!  it only looked at the 7
        System.out.println(allOddDigitsBug(1384));   // false
        System.out.println();

        // ================= THE FLAG VERSION =================
        // Same answers as the early-return version. It just checks every digit.
        System.out.println(allOddDigitsFlag(1357));   // true
        System.out.println(allOddDigitsFlag(1387));   // false
        System.out.println();

        // ================= FREQUENCY OVER RANDOM TRIALS =================
        // Flip a coin 100,000 times. How often is it heads?
        int trials = 100000;
        int heads = 0;
        for (int i = 0; i < trials; i++) {
            if (Math.random() < 0.5) {
                heads++;
            }
        }
        System.out.println(heads / trials);            // 0  int division!
        System.out.println((double) heads / trials);   // about 0.5 (changes every run)
        System.out.println();

        // Roll two dice. How often is the sum 7?
        int sevens = 0;
        for (int i = 0; i < trials; i++) {
            int die1 = (int) (Math.random() * 6) + 1;
            int die2 = (int) (Math.random() * 6) + 1;
            if (die1 + die2 == 7) {
                sevens++;
            }
        }
        System.out.println("sum of 7: " + (double) sevens / trials);   // about 0.1667
        System.out.println("exact:    " + 1.0 / 6);                    // 0.16666666666666666
        // More trials -> closer to the exact answer, but almost never exactly equal.
    }

    public static boolean hasEvenDigit(int n) {
        while (n > 0) {
            if (n % 10 % 2 == 0) {
                return true;    // found one: done
            }
            n = n / 10;
        }
        return false;           // checked them all, none were even
    }

    public static boolean allOddDigits(int n) {
        while (n > 0) {
            if (n % 10 % 2 == 0) {
                return false;   // found one that fails: done
            }
            n = n / 10;
        }
        return true;            // only AFTER checking every digit
    }

    public static boolean allOddDigitsBug(int n) {
        while (n > 0) {
            if (n % 10 % 2 == 0) {
                return false;
            } else {
                return true;    // BUG: decides after the first digit
            }
        }
        return true;
    }

    public static boolean allOddDigitsFlag(int n) {
        boolean allOdd = true;
        while (n > 0) {
            if (n % 10 % 2 == 0) {
                allOdd = false;   // never set it back to true!
            }
            n = n / 10;
        }
        return allOdd;
    }
}
