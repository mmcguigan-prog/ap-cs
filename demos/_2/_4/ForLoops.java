package demos._2._4;

// Unit 2, Lesson 4 - Demo B: for Loops (Topic 2.8)
// A for loop is a while loop with its three parts written on one line.

public class ForLoops {

    public static void main(String[] args) {

        // ================= THE THREE PARTS =================
        //   for (initialize; condition; update)
        // initialize runs ONCE. Then: condition, body, update, condition, body, update, ...
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();                  // 1 2 3 4 5

        // ================= THE SAME LOOP AS A while =================
        int j = 1;                             // initialize moves above the loop
        while (j <= 5) {                       // condition stays
            System.out.print(j + " ");
            j++;                               // update moves to the END of the body
        }
        System.out.println();                  // 1 2 3 4 5

        // ================= OTHER UPDATES =================
        for (int i = 10; i > 0; i -= 3) {      // counting down by 3
            System.out.print(i + " ");
        }
        System.out.println();                  // 10 7 4 1

        for (int i = 1; i < 100; i *= 2) {     // doubling
            System.out.print(i + " ");
        }
        System.out.println();                  // 1 2 4 8 16 32 64

        // A while loop with a known start, stop and step becomes a for loop
        // int p = 1; while (p < 200) { ...; p *= 3; }   is the same as:
        for (int p = 1; p < 200; p *= 3) {
            System.out.print(p + " ");
        }
        System.out.println();                  // 1 3 9 27 81

        // ================= LOOP VARIABLE SCOPE =================
        // A variable declared in the header (or the body) only exists inside the loop
        for (int i = 0; i < 3; i++) {
            int doubled = i * 2;
            System.out.print(doubled + " ");
        }
        System.out.println();                  // 0 2 4
        // System.out.println(i);              // won't compile: cannot find symbol i
        // System.out.println(doubled);        // won't compile: cannot find symbol doubled

        // Since i is gone, a second loop can reuse the name
        for (int i = 0; i < 3; i++) {
            System.out.print(i);
        }
        System.out.println();                  // 012

        // Declare it BEFORE the loop if you need it afterwards
        int k;
        for (k = 0; k < 3; k++) {
            System.out.print(k);
        }
        System.out.println(" then k = " + k);  // 012 then k = 3

        // int k2 = 5;
        // for (int k2 = 0; k2 < 3; k2++) { }  // won't compile: k2 is already defined

        // ================= LOOPING OVER A STRING =================
        String word = "iteration";
        String vowels = "";
        for (int i = 0; i < word.length(); i++) {        // i < length(), never <=
            String letter = word.substring(i, i + 1);
            if ("aeiou".indexOf(letter) != -1) {
                vowels += letter;
            }
        }
        System.out.println(vowels);                      // ieaio

        // Every other letter: change the update
        String skip = "";
        for (int i = 0; i < word.length(); i += 2) {
            skip += word.substring(i, i + 1);
        }
        System.out.println(skip);                        // ieain
    }
}
