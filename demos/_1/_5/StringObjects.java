package demos._1._5;

public class StringObjects {

    public static void main(String[] args) {

        // ================= Strings are objects too =================
        String a = "hello"; // a string literal makes a String object
        String b = new String("hello"); // so does the constructor
        System.out.println(a.length()); // calling an instance method on a String
        System.out.println(a == b); // false: two different objects
        System.out.println(a.equals(b)); // true: same characters (more on this in String Manipulation)
        System.out.println();

        // ================= Scanner is an object =================
        // Scanner input = new Scanner(System.in);
        // Scanner -> the class
        // input -> a variable that holds a reference to the object
        // new Scanner(...) -> calls the Scanner(InputStream) constructor
        // input.nextInt() -> an instance method call
    }
}
