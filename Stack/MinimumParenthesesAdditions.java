
## Approach: Greedy

1. Initialize two variables:
   - `open` to count unmatched opening parentheses.
   - `close` to count unmatched closing parentheses.

2. Traverse the string character by character.
3. If the current character is `(`, increment `open`.
4. If the current character is `)`:
   - If `open > 0`, decrement `open` because the closing parenthesis matches an opening parenthesis.
   - Otherwise, increment `close` because this closing parenthesis has no matching opening parenthesis.
5. After traversing the string, return `open + close`.

**Why does this work?**

- `open` stores the number of unmatched opening parentheses.
- `close` stores the number of unmatched closing parentheses.
- Both counts represent the parentheses that need to be added to make the string valid.

## Java Code

```java
class Solution {
    public int minParentheses(String s) {
        int open = 0;
        int close = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                open++;
            } else {
                if (open > 0) {
                    open--;
                } else {
                    close++;
                }
            }
        }

        return open + close;
    }
}
```

## Complexity Analysis

**Time Complexity:** `O(N)` — We traverse the string once.

**Space Complexity:** `O(1)` — Only two variables are used to track unmatched parentheses.

## Key Concepts

- Greedy Algorithm
- String Traversal
- Parentheses Matching
- Counter Technique
``` id="minparen"

**Commit message:**

```text
Find minimum parentheses additions using greedy approach
```

**Important interview point:** You don't need a stack here because you only need to count unmatched parentheses, not track their positions. This makes the solution use `O(1)` auxiliary space.

*Note:* Your method solves the problem of minimum parentheses additions needed to make a string valid, not the minimum number of reversals problem.
