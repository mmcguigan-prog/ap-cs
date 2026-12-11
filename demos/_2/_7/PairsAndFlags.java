package demos._2._7;

// Unit 2, Lesson 7 - Demo C: Comparing Pairs and Stopping Early (Topics 2.10, 2.11)
// Where the inner loop STARTS decides which pairs you get.

public class PairsAndFlags {

    public static void main(String[] args) {
        String word = "LOOP";

        // ================= ALL PAIRS =================
        // j starts at 0: every letter is paired with every letter, including itself.
        // 4 * 4 = 16 pairs
        for (int i = 0; i < word.length(); i++) {
            for (int j = 0; j < word.length(); j++) {
                System.out.print(i + "" + j + " ");
            }
        }
        System.out.println();
        // 00 01 02 03 10 11 12 13 20 21 22 23 30 31 32 33

        // ================= UNIQUE PAIRS =================
        // j starts at i + 1: each pair of DIFFERENT positions shows up exactly once.
        // 3 + 2 + 1 + 0 = 6 pairs
        for (int i = 0; i < word.length(); i++) {
            for (int j = i + 1; j < word.length(); j++) {
                System.out.print(i + "" + j + " ");
            }
        }
        System.out.println();
        // 01 02 03 12 13 23
        System.out.println();

        // ================= COUNTING MATCHING PAIRS =================
        // "bookkeeper": o o, k k, and e e e (3 pairs of e's) -> 1 + 1 + 3 = 5
        String s = "bookkeeper";
        int matches = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j < s.length(); j++) {
                if (s.substring(i, i + 1).equals(s.substring(j, j + 1))) {
                    matches++;
                }
            }
        }
        System.out.println(s + " has " + matches + " matching pairs");   // 5

        // ================= STOPPING EARLY WITH A FLAG =================
        // Do any two letters match? Once we know, there's no reason to keep looking.
        // found goes in BOTH loop conditions, so both loops stop.
        String t = "banana bread";
        boolean found = false;
        int checks = 0;
        for (int i = 0; i < t.length() && !found; i++) {
            for (int j = i + 1; j < t.length() && !found; j++) {
                checks++;
                if (t.substring(i, i + 1).equals(t.substring(j, j + 1))) {
                    found = true;
                    System.out.println("match: \"" + t.substring(i, i + 1) + "\" at " + i + " and " + j);
                }
            }
        }
        System.out.println("found: " + found + " after " + checks + " checks");
        // match: "b" at 0 and 7
        // found: true after 7 checks (without the flag it would make all 66 checks)
        System.out.println();

        // If the flag is only in the INNER condition, the inner loop stops,
        // but the outer loop keeps going and the inner loop never runs again (found is still true).
        // It wastes outer iterations but gives the same answer.
        found = false;
        int outerRuns = 0;
        for (int i = 0; i < t.length(); i++) {
            outerRuns++;
            for (int j = i + 1; j < t.length() && !found; j++) {
                if (t.substring(i, i + 1).equals(t.substring(j, j + 1))) {
                    found = true;
                }
            }
        }
        System.out.println("flag only inside: outer loop ran " + outerRuns + " times");   // 12
    }
}
