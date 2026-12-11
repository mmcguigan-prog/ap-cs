package demos._2._6;

// Unit 2, Lesson 6 - Demo C: Checking Letters, Comparing Words, Shifting Letters (Topic 2.10)
// "What kind of letter is this?" Look it up in a String that lists every letter of that kind.

public class CheckLetters {

    public static void main(String[] args) {
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        // ================= IS IT IN THE LIST? =================
        // indexOf returns -1 when the letter isn't in the list
        System.out.println(upper.indexOf("Q"));   // 16
        System.out.println(upper.indexOf("q"));   // -1
        System.out.println();

        // ================= ANY: one is enough =================
        System.out.println(hasCapital("hello World"));   // true
        System.out.println(hasCapital("hello world"));   // false

        // ================= ALL: one counterexample is enough =================
        System.out.println(allCapitals("NASA"));   // true
        System.out.println(allCapitals("NaSA"));   // false
        System.out.println(allCapitals(""));       // true: no letter breaks the rule
        System.out.println();

        // ================= LONGEST STRETCH =================
        // Count the current stretch. Keep the best one with Math.max.
        System.out.println(longestCapitalStretch("abCDEfgHIjk"));   // 3
        System.out.println();

        // ================= ALPHABETICAL ORDER =================
        // Like finding a max: keep the best so far, and compare each new one to it
        String word = "computer";
        String latest = word.substring(0, 1);
        for (int i = 1; i < word.length(); i++) {
            String letter = word.substring(i, i + 1);
            if (letter.compareTo(latest) > 0) {
                latest = letter;
            }
        }
        System.out.println("latest letter in the alphabet: " + latest);   // u
        System.out.println("apple".compareTo("apricot") < 0);   // true: first difference is p vs r
        System.out.println();

        // ================= SHIFTING LETTERS =================
        // To get the next letter, find its index in the alphabet and add 1.
        // % 26 wraps Z back around to A.
        System.out.println(nextLetters("HAL"));   // IBM
        System.out.println(nextLetters("ZOO"));   // APP
        System.out.println(nextLetters("A-Z!"));  // B-A!  (not in the alphabet? keep it as is)
    }

    public static boolean hasCapital(String str) {
        boolean found = false;
        for (int i = 0; i < str.length(); i++) {
            if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ".indexOf(str.substring(i, i + 1)) != -1) {
                found = true;
            }
        }
        return found;
    }

    public static boolean allCapitals(String str) {
        for (int i = 0; i < str.length(); i++) {
            if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ".indexOf(str.substring(i, i + 1)) == -1) {
                return false;   // found one that isn't a capital. No need to look further.
            }
        }
        return true;   // made it through every letter
    }

    public static int longestCapitalStretch(String str) {
        int current = 0;
        int best = 0;
        for (int i = 0; i < str.length(); i++) {
            if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ".indexOf(str.substring(i, i + 1)) != -1) {
                current++;
                best = Math.max(best, current);
            } else {
                current = 0;
            }
        }
        return best;
    }

    public static String nextLetters(String str) {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            String letter = str.substring(i, i + 1);
            int index = alphabet.indexOf(letter);
            if (index == -1) {
                result += letter;
            } else {
                int newIndex = (index + 1) % 26;
                result += alphabet.substring(newIndex, newIndex + 1);
            }
        }
        return result;
    }
}
