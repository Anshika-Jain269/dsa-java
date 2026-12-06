
## Approach: Sliding Window + HashSet

1. Initialize two pointers, `start` and `end`, at index `0`.
2. Create a `HashSet` to store the characters present in the current window.
3. Traverse the string using the `end` pointer.
4. If the current character is not present in the set:
   - Add the character to the set.
   - Move the `end` pointer forward.
   - Update the maximum length using `Math.max()`.
5. If the character is already present:
   - Remove the character at the `start` pointer from the set.
   - Move the `start` pointer forward.
6. Continue until the `end` pointer reaches the end of the string.
7. Return the maximum length.

**Why does this work?**

The sliding window maintains a substring containing only unique characters. Whenever a duplicate character is found, we shrink the window from the left until the duplicate is removed.

## Java Code

```java
import java.util.*;

class Solution {
    public int longestUniqueSubstr(String s) {
        int start = 0;
        int end = 0;
        int maxlen = 0;

        Set<Character> set = new HashSet<>();

        while (end < s.length()) {
            if (!set.contains(s.charAt(end))) {
                set.add(s.charAt(end));
                end++;
                maxlen = Math.max(maxlen, set.size());
            } else {
                set.remove(s.charAt(start));
                start++;
            }
        }

        return maxlen;
    }
}
```

## Complexity Analysis

**Time Complexity:** `O(N)` — Each character is added to and removed from the HashSet at most once.

**Space Complexity:** `O(min(N, K))` — The HashSet stores unique characters in the current window, where `K` is the character set size.

## Key Concepts

- Sliding Window
- Two Pointer Technique
- HashSet
- String Traversal
- Duplicate Character Handling
```

**Commit message:**

```text
Find longest substring with distinct characters using sliding window
```

**Important interview point:** We do not move the `end` pointer when a duplicate is found. We first remove characters from the left side until the duplicate is removed, ensuring that the current window always contains unique characters.
