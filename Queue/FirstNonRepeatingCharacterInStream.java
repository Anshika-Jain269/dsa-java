
## Approach: Queue + Frequency Array

1. Create a frequency array of size 26 to store the count of each lowercase character.
2. Create a Queue to maintain characters in the order they appear.
3. Initialize a `StringBuilder` to store the answer after processing each character.
4. Traverse the string character by character:
   - Increment the frequency of the current character.
   - Add the character to the queue.
   - Remove characters from the front of the queue while their frequency is greater than 1.
   - If the queue becomes empty, append `#` to the answer.
   - Otherwise, append the front element of the queue because it is the first non-repeating character.
5. Return the final answer.

**Why does this work?**

- The frequency array tracks how many times each character appears.
- The queue maintains the insertion order of characters.
- Removing repeated characters from the front ensures that the queue's front always represents the first non-repeating character.

## Java Code

```java id="f8m2kx"
import java.util.*;

class Solution {
    public String firstNonRepeating(String s) {
        int[] freq = new int[26];
        Queue<Character> q = new LinkedList<>();
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            freq[ch - 'a']++;
            q.offer(ch);

            while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
                q.poll();
            }

            if (q.isEmpty()) {
                ans.append('#');
            } else {
                ans.append(q.peek());
            }
        }

        return ans.toString();
    }
}
```

## Complexity Analysis

**Time Complexity:** `O(N)` — Each character is inserted into the queue once and removed at most once.

**Space Complexity:** `O(N)` — The queue and result string can store up to N characters. The frequency array uses constant space.

## Key Concepts

- Queue
- Frequency Array
- String Traversal
- First Non-Repeating Character
- FIFO (First In, First Out)
``` id="fnrc1"

**Commit message:**

```text
Find first non-repeating character in a stream using queue
```

**Important interview point:** We use a queue because it maintains the order in which characters arrive. The frequency array helps identify repeated characters, while the queue's front gives the first non-repeating character.
