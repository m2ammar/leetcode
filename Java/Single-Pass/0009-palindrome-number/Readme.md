# 9. Palindrome Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)
![Topic](https://img.shields.io/badge/Topic-Java-orange)
![Status](https://img.shields.io/badge/Status-Accepted-success)

**Concepts:** `%` · `/` · while loop · digit extraction · integer overflow · long

---

## ✅ Problem Summary

- Given an integer `x`, return `true` if it reads the same forwards and backwards
- Negative numbers are never palindromes
- Follow-up: solve it without converting the integer to a string

---

## 💡 Solution

```java
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        long rev = 0;
        int temp = x;

        while (x > 0) {
            int digit = x % 10;
            rev = rev * 10 + digit;
            x = x / 10;
        }

        return rev == temp;
    }
}
```

---

## 🧩 Breakdown

| Line | What it does |
|------|--------------|
| `if (x < 0) return false` | Rejects negatives immediately (the `-` has no mirror) |
| `long rev = 0` | Holds the reversed number; `long` prevents overflow |
| `int temp = x` | Saves the original, since the loop destroys `x` |
| `x % 10` | Extracts the last digit |
| `rev * 10 + digit` | Shifts `rev` left one place and appends the digit |
| `x / 10` | Drops the last digit |
| `rev == temp` | A palindrome equals its own reverse |

---

## 🤔 Why reverse the number?

A palindrome reads the same in both directions, so if the reversed number equals the original, it is one.

Trace for `x = 1221`:

| Pass | digit | rev | x |
|------|-------|-----|------|
| 1 | 1 | 1 | 122 |
| 2 | 2 | 12 | 12 |
| 3 | 2 | 122 | 1 |
| 4 | 1 | 1221 | 0 |

`rev == temp` → `true`.

---

## 🔁 Why not convert to a String?

Comparing a String with its reverse works, but it uses extra memory and the follow-up asks for a solution without strings. Digit extraction with `%` and `/` is O(1) extra space and is reused in many later problems.

---

## ⚠️ Common Mistakes

**1. Declaring `rev` inside the loop**
```java
while (x > 0) {
    int rev = x % 10;   // recreated every pass
}
```
Fix: declare `rev` before the loop so it survives between passes.

**2. Overwriting instead of accumulating**
```java
rev = x % 10;           // only ever holds one digit
```
Fix: `rev = rev * 10 + digit;`

**3. Wrong loop condition**
```java
while (x / 10 > 0)      // skips the last digit
```
Fix: `while (x > 0)`.

**4. Comparing against a destroyed `x`**
After the loop `x` is 0. Save the original in `temp` first.

**5. Integer overflow**
Reversing `2147483647` gives 7463847412, which exceeds the `int` max. Java wraps silently, so use `long`.

---

## ⏱️ Complexity

- **Time:** O(log₁₀ n), one step per digit
- **Space:** O(1)

---

## 🧠 Key Learnings

- `x % 10` gets the last digit; `x / 10` drops it
- `rev * 10 + digit` is the append-a-digit pattern
- Java `int` overflow is silent, so check the limits when building a number
- Primitives have no `.length`; `String` uses `.length()` and arrays use `.length`
- Next: half-reversal (`while (x > rev)`) avoids overflow entirely

---

## 🏁 Final Solution

```java
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        long rev = 0;
        int temp = x;

        while (x > 0) {
            int digit = x % 10;
            rev = rev * 10 + digit;
            x = x / 10;
        }

        return rev == temp;
    }
}
```
