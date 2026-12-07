
## Approach: Monotonic Stack

1. Initialize an `ArrayList` named `result` with `-1` for every index.
2. Create a stack to store elements that can be the next greater elements.
3. Traverse the array from right to left.
4. For each element:
   - Store the current element in `curr`.
   - Remove all elements from the stack that are smaller than or equal to `curr`, because they cannot be the next greater element.
   - If the stack is not empty, its top element is the next greater element. Store it in the result.
   - Push the current element into the stack.
5. Return the result array.

**Why do we traverse from right to left?**

We need to find the next greater element on the right side of each element. Traversing backwards allows us to maintain useful candidates in the stack.

## Java Code

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        int n = arr.length;

        ArrayList<Integer> result = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            result.add(-1);
        }

        for (int i = n - 1; i >= 0; i--) {
            int curr = arr[i];

            while (!stack.isEmpty() && stack.peek() <= curr) {
                stack.pop();
            }

            if (!stack.isEmpty()) {
                result.set(i, stack.peek());
            }

            stack.push(curr);
        }

        return result;
    }
}
```

## Complexity Analysis

**Time Complexity:** `O(N)` — Each element is pushed into the stack once and popped at most once.

**Space Complexity:** `O(N)` — The result list and stack can both store up to N elements.

## Key Concepts

- Stack
- Monotonic Stack
- Array Traversal
- Next Greater Element
- Right-to-Left Traversal
``` 

**Commit message:**

```text
Find next greater element using monotonic stack
```

**Important interview point:** We pop elements smaller than or equal to the current element because they cannot be the next greater element for it. The remaining stack top is the nearest greater element on the right.
