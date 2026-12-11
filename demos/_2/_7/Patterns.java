package demos._2._7;

// Unit 2, Lesson 7 - Demo B: Printing Patterns (Topic 2.11)
// Outer loop = rows. Inner loop = what goes on each row. println goes AFTER the inner loop.

public class Patterns {

    public static void main(String[] args) {

        // ================= RECTANGLE =================
        // Every row has the same length
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 6; col++) {
                System.out.print("#");
            }
            System.out.println();   // end the row
        }
        // ######
        // ######
        // ######
        System.out.println();

        // ================= TRIANGLE =================
        // Row 1 has 1 star, row 2 has 2 stars... so the inner bound is row
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // *
        // **
        // ***
        // ****
        System.out.println();

        // Upside down: start the outer loop at the top and count down
        for (int row = 4; row >= 1; row--) {
            for (int col = 1; col <= row; col++) {
                System.out.print(col);
            }
            System.out.println();
        }
        // 1234
        // 123
        // 12
        // 1
        System.out.println();

        // ================= SPACES, THEN STARS =================
        // Two inner loops, one after the other. Row r: (4 - r) spaces, then r stars
        for (int row = 1; row <= 4; row++) {
            for (int s = 0; s < 4 - row; s++) {
                System.out.print(" ");
            }
            for (int s = 0; s < row; s++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //    *
        //   **
        //  ***
        // ****
        System.out.println();

        // ================= LINING UP COLUMNS =================
        // One-digit numbers get an extra space so every column is 3 wide
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= 4; col++) {
                int value = row + col;
                if (value < 10) {
                    System.out.print("  " + value);
                } else {
                    System.out.print(" " + value);
                }
            }
            System.out.println();
        }
        //   2  3  4  5
        //   3  4  5  6
        //   4  5  6  7
        //   5  6  7  8
        System.out.println();

        // ================= CHECKERBOARD: AN if INSIDE THE INNER LOOP =================
        // (row + col) is even on one color and odd on the other
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 8; col++) {
                if ((row + col) % 2 == 0) {
                    System.out.print("X");
                } else {
                    System.out.print(".");
                }
            }
            System.out.println();
        }
        // X.X.X.X.
        // .X.X.X.X
        // X.X.X.X.
        // .X.X.X.X
    }
}
