package demos._2._5;

// Unit 2, Lesson 5 - Demo B: Digits and Divisibility (Topic 2.9)
// n % 10 is the last digit. n / 10 chops the last digit off.

public class DigitsAndDivisors {

    public static void main(String[] args) {

        // ================= PULLING DIGITS OFF =================
        int n = 4097;
        System.out.println(n % 10);    // 7
        System.out.println(n / 10);    // 409
        System.out.println(n % 100);   // 97  the last TWO digits
        System.out.println();

        // The digits come out from RIGHT to LEFT
        int copy = n;   // work on a copy if you still need n afterward
        while (copy > 0) {
            System.out.print(copy % 10 + " ");
            copy = copy / 10;
        }
        System.out.println();   // 7 9 0 4
        System.out.println();

        // ================= DIGIT ALGORITHMS =================
        System.out.println(sumDigits(4097));     // 20
        System.out.println(countDigits(4097));   // 4
        System.out.println(countDigits(0));      // 0  ! the loop never runs. 0 really has 1 digit.
        System.out.println(reverse(4097));       // 7904
        System.out.println(reverse(1200));       // 21  ints don't keep leading zeros
        System.out.println();

        // ================= DIVISIBILITY =================
        // a % b == 0 means "b divides a evenly"
        System.out.println(36 % 4 == 0);   // true
        System.out.println(36 % 5 == 0);   // false
        int evens = 0;
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                evens++;
            }
        }
        System.out.println("evens up to 20: " + evens);   // 10
        System.out.println();

        // Print every divisor of 36
        for (int d = 1; d <= 36; d++) {
            if (36 % d == 0) {
                System.out.print(d + " ");
            }
        }
        System.out.println();   // 1 2 3 4 6 9 12 18 36
        // Divisors come in pairs: 2 * 18, 3 * 12, 4 * 9, 6 * 6.
        // One of each pair is at most sqrt(36) = 6. That's why isPrime can stop at Math.sqrt(n).
        System.out.println();

        // ================= isPrime =================
        System.out.println(isPrime(97));   // true
        System.out.println(isPrime(91));   // false (7 * 13)
        System.out.println(isPrime(1));    // false
        System.out.println();

        // ================= GCD =================
        // Repeated subtraction: subtract the smaller from the larger until they match
        System.out.println(gcd(48, 18));   // 6   (48,18) (30,18) (12,18) (12,6) (6,6)
    }

    public static int sumDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n = n / 10;
        }
        return sum;
    }

    public static int countDigits(int n) {
        int count = 0;
        while (n > 0) {
            count++;
            n = n / 10;
        }
        return count;
    }

    // Build the new number one digit at a time: shift left (* 10), then add the digit
    public static int reverse(int n) {
        int result = 0;
        while (n > 0) {
            result = result * 10 + n % 10;
            n = n / 10;
        }
        return result;
    }

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int d = 2; d <= Math.sqrt(n); d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }

    public static int gcd(int a, int b) {
        while (a != b) {
            if (a > b) {
                a -= b;
            } else {
                b -= a;
            }
        }
        return a;
    }
}
