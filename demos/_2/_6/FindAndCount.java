package demos._2._6;

// Unit 2, Lesson 6 - Demo A: Finding and Counting Substrings (Topic 2.10)
// Every String algorithm starts with the same question: which indexes can my loop safely visit?

public class FindAndCount {

    public static void main(String[] args) {
        String word = "bookkeeper";

        // ================= LOOP BOUNDS =================
        // b o o k k e e p e r
        // 0 1 2 3 4 5 6 7 8 9    length() is 10
        // Pieces of length 1 can start at 0 through 9: i < length()
        // Pieces of length 2 can start at 0 through 8: i < length() - 1
        // Pieces of length k can start at 0 through length() - k: i <= length() - k
        for (int i = 0; i <= word.length() - 2; i++) {
            System.out.print(word.substring(i, i + 2) + " ");
        }
        System.out.println();   // bo oo ok kk ke ee ep pe er

        // One step too far: i < word.length() reaches i = 9, and substring(9, 11) doesn't exist
        // for (int i = 0; i < word.length(); i++) {
        //     System.out.print(word.substring(i, i + 2) + " ");   // StringIndexOutOfBoundsException at i = 9
        // }
        System.out.println();

        // ================= COUNT PIECES WITH A PROPERTY =================
        // A "double letter" is a piece of length 2 whose two letters match
        int doubles = 0;
        for (int i = 0; i < word.length() - 1; i++) {
            if (word.substring(i, i + 1).equals(word.substring(i + 1, i + 2))) {
                doubles++;
            }
        }
        System.out.println("double letters: " + doubles);   // 3 (oo, kk, ee)
        System.out.println();

        // ================= OVERLAPPING vs. NON-OVERLAPPING =================
        String text = "abababa";
        String target = "aba";

        // Overlapping: check every starting index
        int overlapping = 0;
        for (int i = 0; i <= text.length() - target.length(); i++) {
            if (text.substring(i, i + target.length()).equals(target)) {
                overlapping++;
            }
        }
        System.out.println("overlapping: " + overlapping);   // 3 (starts at 0, 2, 4)

        // Non-overlapping: after a match, jump past it. The step size changes, so use a while loop.
        int separate = 0;
        int i = 0;
        while (i <= text.length() - target.length()) {
            if (text.substring(i, i + target.length()).equals(target)) {
                separate++;
                i += target.length();   // skip the letters we just used
            } else {
                i++;
            }
        }
        System.out.println("non-overlapping: " + separate);   // 2 (starts at 0 and 4)
        System.out.println();

        // ================= DOES ONE EXIST? =================
        // Start with false. One match is enough to make it true. Never set it back to false.
        boolean hasDouble = false;
        for (int j = 0; j < word.length() - 1; j++) {
            if (word.substring(j, j + 1).equals(word.substring(j + 1, j + 2))) {
                hasDouble = true;
            }
        }
        System.out.println("has a double letter: " + hasDouble);   // true

        // ================= WHERE IS THE FIRST ONE? =================
        // Stop as soon as we find it: put "not found yet" in the loop condition
        int firstDouble = -1;
        int k = 0;
        while (firstDouble == -1 && k < word.length() - 1) {
            if (word.substring(k, k + 1).equals(word.substring(k + 1, k + 2))) {
                firstDouble = k;
            }
            k++;
        }
        System.out.println("first double letter at index " + firstDouble);   // 1
    }
}
