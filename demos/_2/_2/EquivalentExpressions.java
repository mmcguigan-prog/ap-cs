package demos._2._2;

import java.awt.Point;

// Unit 2, Lesson 2 - Demo C: Equivalent Expressions and Comparing Objects (Topic 2.6)

public class EquivalentExpressions {

    public static void main(String[] args) {

        // ================= TRUTH TABLE =================
        // Two expressions are equivalent if they match on EVERY row.
        // De Morgan: !(p && q) is the same as !p || !q
        System.out.println("p q | !(p && q) | !p || !q | !p && !q");
        printRow(true, true);     // true true | false | false | false
        printRow(true, false);    // true false | true | true | false
        printRow(false, true);    // false true | true | true | false
        printRow(false, false);   // false false | true | true | true
        // Columns 1 and 2 always match. Column 3 doesn't: !p && !q is NOT the same.
        System.out.println();

        // ================= DE MORGAN WITH NUMBERS =================
        // Move the ! inside: && becomes ||, and each comparison flips
        // !(x >= 1 && x <= 10)  is the same as  x < 1 || x > 10
        int x = 15;
        System.out.println(!(x >= 1 && x <= 10));   // true
        System.out.println(x < 1 || x > 10);        // true
        // !(x == 0 || x == 5)  is the same as  x != 0 && x != 5
        System.out.println(!(x == 0 || x == 5));    // true
        System.out.println(x != 0 && x != 5);       // true
        System.out.println();

        // ================= NOT EQUIVALENT: ONE COUNTEREXAMPLE IS ENOUGH =================
        // Are x > 3 || x > 5 and x > 5 the same? Try x = 4.
        int y = 4;
        System.out.println(y > 3 || y > 5);   // true
        System.out.println(y > 5);            // false   -> not equivalent
        System.out.println();

        // ================= == vs. equals ON OBJECTS =================
        // == : do these two variables refer to the SAME object?
        // equals : do these two objects have the same CONTENTS?
        Point p1 = new Point(3, 4);
        Point p2 = new Point(3, 4);
        Point p3 = p1;
        System.out.println(p1 == p2);         // false: two different objects
        System.out.println(p1.equals(p2));    // true:  same x and y
        System.out.println(p1 == p3);         // true:  same object
        p3.translate(1, 1);                   // moves p1 too, since it's the same object
        System.out.println(p1);               // java.awt.Point[x=4,y=5]
        System.out.println(p1.equals(p2));    // false
        System.out.println();

        String s1 = "hi";
        String s2 = new String("hi");
        System.out.println(s1 == s2);         // false
        System.out.println(s1.equals(s2));    // true   always use equals for Strings
        System.out.println();

        // ================= COMPARING TO null =================
        // null isn't an object, so use == to check for it
        String s3 = null;
        System.out.println(s3 == null);       // true
        System.out.println(s1.equals(s3));    // false: fine, s1 is a real object
        // System.out.println(s3.equals(s1)); // NullPointerException: can't call a method on null
        // Safe version: check for null first, and let short-circuit protect the call
        System.out.println(s3 != null && s3.equals(s1));   // false
    }

    public static void printRow(boolean p, boolean q) {
        System.out.println(p + " " + q + " | " + !(p && q) + " | " + (!p || !q) + " | " + (!p && !q));
    }
}
