
## Approach: StringBuilder + Two Pointers

1. Use `trim()` to remove leading and trailing spaces.
2. Use `replaceAll("\\s+", " ")` to replace multiple whitespace characters with a single space.
3. Convert the cleaned string into a `StringBuilder`.
4. Traverse the string using a loop.
5. Skip spaces and identify the starting position of each word.
6. Use two pointers, `left` and `right`, to find the boundaries of the current word.
7. Swap characters from both ends until the word is reversed.
8. Return the modified string using `toString()`.

**Why does this work?**

The approach reverses each individual word while keeping the words in their original order. It also removes unnecessary spaces.

## Java Code

```java
class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder(s.trim().replaceAll("\\s+", " "));

        for (int i = 0; i < sb.length(); i++) {

            if (sb.charAt(i) == ' ') continue;

            if (i == 0 || sb.charAt(i - 1) == ' ') {
                int left = i;
                int right = i;

                while (right < sb.length() && sb.charAt(right) != ' ') {
                    right++;
                }

                right--;

                while (left < right) {
                    char temp = sb.charAt(left);
                    sb.setCharAt(left, sb.charAt(right));
                    sb.setCharAt(right, temp);

                    left++;
                    right--;
                }
            }
        }

        return sb.toString();
    }
}
```

## Complexity Analysis

**Time Complexity:** `O(N)` — String cleaning, traversal and reversing all words take linear time.

**Space Complexity:** `O(N)` — StringBuilder stores the processed string.

## Key Concepts

- String
- StringBuilder
- Two Pointer Technique
- In-place Word Reversal
- String Manipulation
``` id="rword151"

**Commit message:**

```text
Reverse each word in a string using StringBuilder and two pointers
```

### Important interview point

Your approach reverses **each word individually**, not the order of the words.

For example:

- Input: `"hello world"`
- Output: `"olleh dlrow"`

If the problem is LeetCode 151 (*Reverse Words in a String*), the expected output is `"world hello"` instead. Your current implementation solves the individual-word reversal variant, so check which problem statement you're submitting against.
