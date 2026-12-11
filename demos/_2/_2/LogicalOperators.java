package demos._2._2;

// Unit 2, Lesson 2 - Demo B: && || ! and Short-Circuit Evaluation (Topic 2.5)

public class LogicalOperators {

    public static void main(String[] args) {

        // ================= AND, OR, NOT =================
        int age = 16;
        boolean hasPermit = true;
        System.out.println(age >= 16 && hasPermit);    // true: both are true
        System.out.println(age >= 18 || hasPermit);    // true: at least one is true
        System.out.println(!hasPermit);                // false
        boolean teen = age >= 13 && age <= 19;          // a range needs two comparisons
        System.out.println("teen: " + teen);           // teen: true
        // boolean bad = 13 <= age <= 19;              // won't compile
        // boolean bad2 = !age;                        // won't compile: ! only works on booleans
        System.out.println();

        // ================= PRECEDENCE =================
        // ! first, then < > == etc., then &&, then ||
        boolean a = true;
        boolean b = true;
        boolean c = false;
        System.out.println(a || b && c);      // true:  means a || (b && c)
        System.out.println((a || b) && c);    // false: the parentheses change the order
        System.out.println(!a || c);          // false: means (!a) || c
        System.out.println(!(a || c));        // false
        System.out.println();

        // ================= SHORT-CIRCUIT =================
        // false && ...  is false, so Java skips the right side
        // true  || ...  is true,  so Java skips the right side
        System.out.println(show("left", false) && show("right", true));   // left false
        System.out.println(show("left", true) || show("right", false));   // left true
        System.out.println(show("left", true) && show("right", false));   // left right false
        System.out.println();

        // ================= SHORT-CIRCUIT AS A GUARD =================
        // Put the safety check FIRST. If it fails, the dangerous part never runs.
        int count = 0;
        int total = 90;
        System.out.println(count != 0 && total / count > 10);   // false (no crash)
        // System.out.println(total / count > 10 && count != 0);   // ArithmeticException: / by zero

        String word = null;
        System.out.println(word != null && word.length() > 3);  // false (no crash)
        System.out.println(word == null || word.length() == 0); // true  (no crash)
        // System.out.println(word.length() > 3 && word != null);  // NullPointerException
    }

    // Prints a label so you can see which side actually ran
    public static boolean show(String label, boolean value) {
        System.out.print(label + " ");
        return value;
    }
}
