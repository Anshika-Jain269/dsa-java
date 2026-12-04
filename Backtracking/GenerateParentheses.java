
## Approach: Backtracking

1. Initialize an empty `result` list to store all valid parentheses combinations.
2. Start the backtracking function with:
   - `current = ""` (empty string)
   - `open = 0` (count of opening brackets)
   - `close = 0` (count of closing brackets)
3. If the current string reaches length `n`, add it to the result list.
4. If the number of opening brackets is less than `n / 2`, add an opening bracket `(` and recursively explore the next possibility.
5. If the number of closing brackets is less than the number of opening brackets, add a closing bracket `)` and recursively explore the next possibility.
6. Continue until all valid combinations are generated.

**Why do these conditions work?**

- `open < n / 2`: Ensures that we never use more than `n / 2` opening brackets.
- `close < open`: Ensures that closing brackets never exceed opening brackets, maintaining a valid parentheses sequence.

## Java Code

```java
import java.util.*;

class Solution {
    ArrayList<String> result = new ArrayList<>();

    public ArrayList<String> generateParentheses(int n) {
        result.clear();
        backtrack("", 0, 0, n);
        return result;
    }

    private void backtrack(String current, int open, int close, int n) {
        if (current.length() == n) {
            result.add(current);
            return;
        }

        if (open < n / 2) {
            backtrack(current + "(", open + 1, close, n);
        }

        if (close < open) {
            backtrack(current + ")", open, close + 1, n);
        }
    }
}
```

## Complexity Analysis

Let `m = n / 2`, where `n` is the total string length.

**Time Complexity:** `O(Cₘ × n)`, where `Cₘ` is the m-th Catalan number. Each valid combination is generated and stored as a string of length `n`.

**Space Complexity:** `O(Cₘ × n)` for storing the result. The recursion stack requires `O(n)` additional space.

## Key Concepts

- Backtracking
- Recursion
- String Generation
- Catalan Numbers
- Constraint-Based Exploration
``` id="genparen1"

**Commit message:**

```text
Generate valid parentheses combinations using backtracking
```

**Important:** Your code uses `n` as the total string length, so it generates `n / 2` pairs. For example, `n = 6` generates combinations containing three pairs of parentheses.
