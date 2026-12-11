package demos._2._5;

import java.util.Scanner;

// Unit 2, Lesson 5 - Demo A: Sum, Average, Min, Max, Count (Topic 2.9)
// Every algorithm here has the same shape: set up a variable BEFORE the loop, update it INSIDE, use it AFTER.
// The last section reads from the keyboard. Try: 88 95 72 100 59 -1

public class SumMinMax {

    public static void main(String[] args) {

        // ================= SUM AND AVERAGE =================
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println(sum);                  // 55
        System.out.println(sum / 10);             // 5   int / int throws away the .5
        System.out.println((double) sum / 10);    // 5.5 cast BEFORE dividing
        System.out.println((double) (sum / 10));  // 5.0 too late: the .5 is already gone
        System.out.println();

        // ================= COUNTING WITH A CONDITION =================
        // A count is a sum that only adds 1 when the condition is true
        int multiples = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                multiples++;
            }
        }
        System.out.println("multiples of 3 up to 100: " + multiples);   // 33
        System.out.println();

        // ================= MAX: THE 0 BUG =================
        // Temperatures: -17, -14, -11, -8, -5. Every one is below 0.
        int max = 0;
        for (int i = 1; i <= 5; i++) {
            int temp = i * 3 - 20;
            if (temp > max) {
                max = temp;
            }
        }
        System.out.println("warmest (bug): " + max);   // 0  not even one of the temperatures!

        // Fix 1: start at the smallest possible int, so the first value always wins
        max = Integer.MIN_VALUE;
        for (int i = 1; i <= 5; i++) {
            int temp = i * 3 - 20;
            if (temp > max) {
                max = temp;
            }
        }
        System.out.println("warmest: " + max);   // -5

        // Fix 2: start at the first real value
        int min = 1 * 3 - 20;
        for (int i = 2; i <= 5; i++) {
            int temp = i * 3 - 20;
            if (temp < min) {
                min = temp;
            }
        }
        System.out.println("coldest: " + min);   // -17
        System.out.println();

        // ================= ALL TOGETHER: A SENTINEL LOOP =================
        // We don't know how many numbers are coming, so we stop at -1 (the sentinel).
        Scanner input = new Scanner(System.in);
        int total = 0;
        int count = 0;
        int high = Integer.MIN_VALUE;
        int low = Integer.MAX_VALUE;

        System.out.print("Number (-1 to stop): ");
        int value = input.nextInt();
        while (value != -1) {   // check BEFORE using the value, so -1 is never counted
            total += value;
            count++;
            if (value > high) {
                high = value;
            }
            if (value < low) {
                low = value;
            }
            System.out.print("Number (-1 to stop): ");
            value = input.nextInt();
        }

        if (count > 0) {   // no numbers means no average (dividing by 0)
            double average = (double) total / count;
            System.out.println("count " + count + ", high " + high + ", low " + low);   // count 5, high 100, low 59
            System.out.println("average " + average);                                   // average 82.8
            System.out.println("rounded " + Math.round(average));                      // rounded 83
        } else {
            System.out.println("No numbers.");
        }
        input.close();
    }
}
