package demos._2._6;

// Unit 2, Lesson 6 - Demo B: Building New Strings (Topic 2.10)
// Strings are immutable. To "change" one, build a new String piece by piece and return it.

public class BuildStrings {

    public static void main(String[] args) {

        // ================= KEEP SOME LETTERS =================
        System.out.println(removeSpaces("a man a plan"));   // amanaplan
        System.out.println();

        // ================= CHANGE SOME LETTERS =================
        System.out.println(doubleLetters("cat"));   // ccaatt
        System.out.println(stutter("hello"));        // h-e-l-l-o
        System.out.println();

        // ================= REPLACE A LONGER PIECE =================
        // When the piece matches, add the replacement and jump past the whole piece
        System.out.println(replaceAnd("this and that and more"));   // this & that & more
        System.out.println(replaceAnd("sand"));                     // s&
        System.out.println();

        // ================= THE CHANGING-STRING BUG =================
        // Don't remove letters from the String you're looping over.
        // When a letter is removed, everything after it shifts left one index,
        // and i++ jumps over the letter that slid into the gap.
        String s = "x-xx-xxx";
        for (int i = 0; i < s.length(); i++) {
            if (s.substring(i, i + 1).equals("x")) {
                s = s.substring(0, i) + s.substring(i + 1);
            }
        }
        System.out.println(s);   // -x-x  (some x's survived!)
        System.out.println(removeLetter("x-xx-xxx", "x"));   // --  (building a new String works)
    }

    public static String removeSpaces(String str) {
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            String letter = str.substring(i, i + 1);
            if (!letter.equals(" ")) {
                result += letter;
            }
        }
        return result;
    }

    public static String doubleLetters(String str) {
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            String letter = str.substring(i, i + 1);
            result += letter + letter;
        }
        return result;
    }

    // Dashes go BETWEEN letters, so there's no dash after the last one
    public static String stutter(String str) {
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            result += str.substring(i, i + 1);
            if (i < str.length() - 1) {
                result += "-";
            }
        }
        return result;
    }

    // The step size depends on whether we matched, so this uses a while loop
    public static String replaceAnd(String str) {
        String result = "";
        int i = 0;
        while (i < str.length()) {
            if (i <= str.length() - 3 && str.substring(i, i + 3).equals("and")) {
                result += "&";
                i += 3;
            } else {
                result += str.substring(i, i + 1);
                i++;
            }
        }
        return result;
    }

    public static String removeLetter(String str, String letter) {
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            if (!str.substring(i, i + 1).equals(letter)) {
                result += str.substring(i, i + 1);
            }
        }
        return result;
    }
}
