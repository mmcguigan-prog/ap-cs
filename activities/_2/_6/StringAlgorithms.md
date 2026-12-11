# String Algorithms

**Unit 2, Lesson 6** | Topic 2.10 | Demos: `FindAndCount`, `BuildStrings`, `CheckLetters`

**References:** Java Quick Reference (String class, Math class)

**Rule for today:** Predict on paper first, then run the code to check. If you were wrong, write down *why*.

---

## Warm-Up: Which Indexes Are Safe?

In Unit 1 you looped over Strings one letter at a time. Today the pieces get longer, and the loop bounds get harder.

1. `s` has length 7. A substring of length 3 starts at index `i`. List every `i` that works. What is the last one? Write it as an expression that uses `s.length()`.
2. Are these two loop headers the same? Explain.
   ```java
   for (int i = 0; i <= s.length() - 3; i++)
   for (int i = 0; i < s.length() - 2; i++)
   ```
3. In Unit 1, `countOccurrences("aaaa", "aa")` returned `3`. Draw brackets under `aaaa` to show the 3 matches. If two matches aren't allowed to share a letter, how many are there?
4. `"0123456789".indexOf(letter) != -1` checks whether `letter` is a digit. What does `"0123456789".indexOf(...)` return for `"7"`? For `"x"`? For `"78"`? Why does the last one mean you must only ever pass it **one** letter?

## Level 1: Loop Bounds (2.10)

`String s = "coding";`

For each loop, write what it prints. If it crashes, write what prints **before** the crash and the value of `i` when it crashes.

| # | Loop | Your prediction | Actual |
|---|---|---|---|
| 1 | `for (int i = 0; i < s.length(); i++)`<br>`    System.out.print(s.substring(i, i + 1));` | | |
| 2 | `for (int i = 0; i < s.length(); i += 2)`<br>`    System.out.print(s.substring(i, i + 2) + " ");` | | |
| 3 | `for (int i = 0; i < s.length() - 2; i++)`<br>`    System.out.print(s.substring(i, i + 3) + " ");` | | |
| 4 | `for (int i = 1; i < s.length(); i++)`<br>`    System.out.print(s.substring(i - 1, i));` | | |
| 5 | `for (int i = s.length(); i > 0; i--)`<br>`    System.out.print(s.substring(i - 1, i));` | | |
| 6 | `for (int i = 0; i < s.length(); i += 4)`<br>`    System.out.print(s.substring(i, i + 2) + " ");` | | |
| 7 | `for (int i = 0; i <= s.length(); i++)`<br>`    System.out.print(s.substring(i, i + 1));` | | |
| 8 | `for (int i = 0; i < s.length(); i++)`<br>`    System.out.print(s.substring(i, i + 2) + " ");` | | |

- Number 4 runs without crashing but it has a bug. What's wrong?
- Number 2 and number 6 both use `substring(i, i + 2)` with `i < s.length()`, and neither crashes. Would they still be safe if `s` were `"codes"`? Why?
- Fix number 8 two different ways: once with `<` and once with `<=`.

**Which of these compile?** For each one that doesn't, explain why. For each one that does, what is stored?
```java
String s = "coding";
String letter = s.substring(2, 3);                       // (1)
boolean isVowel = "aeiou".indexOf(letter);               // (2)
boolean isVowel2 = "aeiou".indexOf(letter) >= 0;         // (3)
String next = s.substring(2, 3) + 1;                     // (4)
int n = s.substring(0, 1);                               // (5)
String tail = s.substring(s.indexOf("d"));               // (6)
```

## Level 2: Counting Matches (2.10)

This method counts matches that **don't overlap**.

```java
public static int countSeparate(String str, String target) {
    int count = 0;
    int i = 0;
    while (i <= str.length() - target.length()) {
        if (str.substring(i, i + target.length()).equals(target)) {
            count++;
            i += target.length();
        } else {
            i++;
        }
    }
    return count;
}
```

1. Trace `countSeparate("aaaaa", "aa")`. Fill in one row each time through the loop.

   | `i` at the start | piece checked | match? | `count` after | `i` after |
   |---|---|---|---|---|
   | | | | | |

2. Why is this a `while` loop and not a `for` loop with `i++`?

3. `countOverlapping` is your `countOccurrences` method from Unit 1. Predict both columns.

   | Call | `countOverlapping` | `countSeparate` |
   |---|---|---|
   | `("aaaaa", "aa")` | | |
   | `("banana", "ana")` | | |
   | `("mississippi", "issi")` | | |
   | `("mississippi", "ss")` | | |

   For which kind of `target` do the two methods always agree?

4. Here is a third way to count, with `indexOf` instead of a loop over indexes.
   ```java
   int count = 0;
   String rest = str;
   while (rest.indexOf(target) != -1) {
       count++;
       rest = rest.substring(rest.indexOf(target) + 1);
   }
   ```
   Does it count overlapping or non-overlapping matches? Change **one thing** to make it count the other kind.

5. **Write it.** A *vowel pair* is two vowels in a row. Write `public static int countVowelPairs(String str)`. Write a helper `public static boolean isVowel(String letter)` first, and use it. (You'll use `isVowel` again in Level 3.)

   | Method | Example call | Expected |
   |---|---|---|
   | `int countVowelPairs(String str)` | `countVowelPairs("beautiful")` | `2` |
   | | `countVowelPairs("queueing")` | `4` |
   | | `countVowelPairs("rhythm")` | `0` |

## Level 3: Building New Strings (2.10)

**What goes wrong?** This is supposed to remove every `a`. Predict the output, then run it.
```java
String w = "aardvark";
for (int i = 0; i < w.length(); i++) {
    if (w.substring(i, i + 1).equals("a")) {
        w = w.substring(0, i) + w.substring(i + 1);
    }
}
System.out.println(w);
```
- Which `a` survived? Explain exactly what happened to it.
- Fix it by building a **new** String instead of changing `w`.

**Write it.** Write each as a `static` method and test it from `main`.

| Method | Example call | Expected |
|---|---|---|
| `String removeVowels(String str)` | `removeVowels("programming")` | `"prgrmmng"` |
| | `removeVowels("aardvark")` | `"rdvrk"` |
| `String replaceAll(String str, String target, String replacement)` | `replaceAll("the cat sat on the mat", "at", "og")` | `"the cog sog on the mog"` |
| | `replaceAll("banana", "ana", "_")` | `"b_na"` |
| | `replaceAll("aaa", "a", "aa")` | `"aaaaaa"` |
| `String compress(String str)` | `compress("aaabcc")` | `"a3b1c2"` |
| | `compress("abc")` | `"a1b1c1"` |
| | `compress("")` | `""` |

- `replaceAll` should not crash when the target could run past the end of `str`. Which `&&` short-circuit keeps it safe?
- `replaceAll("banana", "ana", "_")` gives `"b_na"`, not `"b__"`. Why?
- `compress` is supposed to make Strings shorter. When does it make them **longer**?

**Challenge:** Write `String expand(String str)` that undoes `compress`: `expand("a3b1c2")` returns `"aaabcc"`. Turn the digit into an int with `"0123456789".indexOf(digit)`. Then test `expand(compress("mississippi"))`. Now try `compress("wwwwwwwwwwwwb")`. Why can't your `expand` undo that one?

## Level 4: Letter Checks and Secret Codes (2.10, 2.9)

**Write it.** Use your `isVowel` helper from Level 2.

| Method | Example call | Expected |
|---|---|---|
| `boolean allVowels(String str)` | `allVowels("aeiou")` | `true` |
| | `allVowels("queue")` | `false` |
| | `allVowels("")` | `true` |
| `boolean containsDigit(String str)` | `containsDigit("abc123")` | `true` |
| | `containsDigit("password")` | `false` |
| `int longestRun(String str)` | `longestRun("aabbbbcc")` | `4` |
| | `longestRun("abc")` | `1` |
| | `longestRun("")` | `0` |

- Why should `allVowels("")` be `true`? (Think about what it would take to make it `false`.)
- Write `containsDigit` with a `while` loop that **stops** at the first digit. Don't use `break`.
- In `longestRun`, keep the length of the current run and the best run so far. Use `Math.max` to update the best.

**Caesar cipher.** Julius Caesar hid messages by shifting each letter forward in the alphabet. With a shift of 3, `a` becomes `d`, `b` becomes `e`, and `z` wraps around to `c`.

Write `public static String caesar(String str, int shift)` for lowercase letters. Anything that isn't a lowercase letter (spaces, punctuation) stays the same. **Don't do math on characters.** Use an alphabet String:
```java
String alphabet = "abcdefghijklmnopqrstuvwxyz";
```
Find the letter's index with `indexOf`, add the shift, use `% 26` to wrap around, then get the new letter with `substring`.

| Call | Expected |
|---|---|
| `caesar("hello", 3)` | `"khoor"` |
| `caesar("xyz", 3)` | `"abc"` |
| `caesar("hello world!", 13)` | `"uryyb jbeyq!"` |
| `caesar("khoor", 23)` | `"hello"` |

1. Why does shifting by 23 undo a shift of 3?
2. Predict what `caesar("abc", -1)` does, then run it. Use what you know about `%` with negative numbers (Unit 1) to explain the result.
3. Fix `caesar` so it works for **any** int shift. `caesar("abc", -1)` should give `"zab"` and `caesar("abc", 53)` should give `"bcd"`.

## Level 5: Text Stats With Scanner

Write `TextStats.java`. Read one line with `nextLine()` and print these stats about it:

- the number of words
- the longest word (if there's a tie, the first one)
- the word that comes first alphabetically, using `compareTo`
- the most common vowel and how many times it appears (if there's a tie, the one that comes first in `"aeiou"`)

Requirements:
- Write `public static int countLetter(String text, String letter)` and call it from a loop over `"aeiou"`. Don't write five separate counting loops.
- Find the words with `indexOf(" ")` and `substring`, like the last level of Unit 1, Lesson 6. Don't use `split`. Two spaces in a row must not count as an extra word.

```
Text: the rain in spain stays mainly in the plain
Words: 9
Longest word: mainly
First alphabetically: in
Most common vowel: i (6 times)
```

```
Text: Pack my box with  five dozen liquor jugs
Words: 8
Longest word: liquor
First alphabetically: Pack
Most common vowel: i (3 times)
```

- In the second run, why does `Pack` come first alphabetically?
- `i` and `o` both appear 3 times. What in your code made it print `i`?
