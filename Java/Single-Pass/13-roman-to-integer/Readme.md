# 13. Roman to Integer

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)
![Topic](https://img.shields.io/badge/Topic-Java-orange)
![Status](https://img.shields.io/badge/Status-Accepted-success)

**Concepts:** `Single Pass` · `HashMap` · `String Traversal` · `Look-ahead Comparison`

---

## ✅ Problem Summary

- Convert a valid Roman numeral string (`I V X L C D M`) to an integer
- Symbols are normally added from left to right (`XII = 10 + 1 + 1`)
- Six subtraction cases: `IV`, `IX`, `XL`, `XC`, `CD`, `CM`
- Input is always valid, length 1 to 15, range 1 to 3999

---

## 💡 Solution

```java
import java.util.HashMap;

class Solution {
    public int romanToInt(String s) {
        HashMap<Character, Integer> roman = new HashMap<>();

        roman.put('I', 1);
        roman.put('V', 5);
        roman.put('X', 10);
        roman.put('L', 50);
        roman.put('C', 100);
        roman.put('D', 500);
        roman.put('M', 1000);

        int result = 0;

        for (int i = 0; i < s.length() - 1; i++) {

            if (roman.get(s.charAt(i)) < roman.get(s.charAt(i + 1))) {
                result -= roman.get(s.charAt(i));
            } else {
                result += roman.get(s.charAt(i));
            }
        }
        result += roman.get(s.charAt(s.length() - 1));

        return result;
    }
}
```

---

## 🧩 Breakdown

| Part | What it does |
|---|---|
| `HashMap<Character, Integer> roman` | Maps each symbol to its value for O(1) lookup |
| `for (i = 0; i < s.length() - 1; i++)` | Visits every character except the last, so `i + 1` is always valid |
| `roman.get(s.charAt(i)) < roman.get(s.charAt(i + 1))` | Checks whether a smaller symbol sits before a larger one (a subtraction case) |
| `result -= ...` | Subtracts the current symbol when it is smaller than the next |
| `result += ...` | Adds the current symbol otherwise |
| `result += roman.get(last char)` | The last symbol is always added, since nothing follows it |

---

## 🤔 Why compare with the next character?

A symbol is subtracted only when a **larger** symbol comes right after it. That single rule covers all six subtraction cases, so there's no need to hard-code `IV`, `IX`, and the rest.

```
 M    C    M    X    C    I    V
1000 100  1000  10  100   1    5
 +    -    +    -    +    -    +(last)
```

Trace for `MCMXCIV`:

| i | Current | Next | Smaller than next? | Running total |
|---|---|---|---|---|
| 0 | M (1000) | C | No | +1000 → 1000 |
| 1 | C (100) | M | Yes | −100 → 900 |
| 2 | M (1000) | X | No | +1000 → 1900 |
| 3 | X (10) | C | Yes | −10 → 1890 |
| 4 | C (100) | I | No | +100 → 1990 |
| 5 | I (1) | V | Yes | −1 → 1989 |
| last | V (5) | none | n/a | +5 → **1994** |

---

## 🧱 Why not other approaches?

| Approach | Verdict |
|---|---|
| Replace `IV`, `IX`, `XL`... with special tokens, then sum | Works, but needs extra string operations and is easy to get wrong |
| Scan right to left, subtract if smaller than the previous | Also valid and slightly shorter, but left-to-right matches how the numeral is read |
| **Left to right with a look-ahead (this solution)** | One pass, no special cases, easy to trace by hand |

---

## 📚 Subtraction Pairs at a Glance

| Pair | Value |
|---|---|
| `IV` / `IX` | 4 / 9 |
| `XL` / `XC` | 40 / 90 |
| `CD` / `CM` | 400 / 900 |

---

## ⚠️ Common Mistakes

**Looping to `s.length()` and reading `i + 1`**

```java
for (int i = 0; i < s.length(); i++) {
    ... s.charAt(i + 1) ...   // StringIndexOutOfBoundsException on the last index
}
```

Fix: loop to `s.length() - 1` and add the last symbol after the loop.

**Forgetting the last character**

Stopping the loop early and never adding the final symbol gives an answer that is too small. For `III` you'd get 2.

**Using `<=` instead of `<`**

Equal neighbours such as `II` must be added, not subtracted. Only a strictly smaller symbol before a larger one is subtracted.

---

## ⏱️ Time Complexity

- **Time:** O(n), a single pass over the string
- **Space:** O(1), because the map always holds exactly 7 entries

---

## 🔑 Key Learnings

- A subtraction case is just "smaller symbol before a larger symbol", so no special cases are needed
- The last element needs separate handling when the loop uses `i + 1`
- A `HashMap` gives clean O(1) symbol lookup
- Reading the next element (look-ahead) is a reusable pattern for string and array problems

---

## 🏁 Final Solution

```java
import java.util.HashMap;

class Solution {
    public int romanToInt(String s) {
        HashMap<Character, Integer> roman = new HashMap<>();

        roman.put('I', 1);
        roman.put('V', 5);
        roman.put('X', 10);
        roman.put('L', 50);
        roman.put('C', 100);
        roman.put('D', 500);
        roman.put('M', 1000);

        int result = 0;

        for (int i = 0; i < s.length() - 1; i++) {

            if (roman.get(s.charAt(i)) < roman.get(s.charAt(i + 1))) {
                result -= roman.get(s.charAt(i));
            } else {
                result += roman.get(s.charAt(i));
            }
        }
        result += roman.get(s.charAt(s.length() - 1));

        return result;
    }
}
```
