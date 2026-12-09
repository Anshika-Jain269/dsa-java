
## Approach: Two Stack Technique

1. Create two stacks:
   - `st`: Stores all stack elements.
   - `minst`: Stores the minimum elements.

2. **Push Operation:**
   - Push the element into `st`.
   - If `minst` is empty or the new element is smaller than or equal to its top, push it into `minst`.

3. **Pop Operation:**
   - If the main stack is empty, return.
   - Remove the top element from `st`.
   - If the removed element equals the top of `minst`, remove it from `minst` too.

4. **Peek Operation:**
   - Return the top element of `st`.
   - If the stack is empty, return `-1`.

5. **GetMin Operation:**
   - Return the top element of `minst`, which represents the minimum element.
   - If the stack is empty, return `-1`.

6. **IsEmpty Operation:**
   - Check whether the main stack is empty.

**Why does this work?**

The minimum stack maintains the minimum elements in the order they appear in the main stack. Whenever the current minimum is removed from the main stack, it is also removed from the minimum stack, allowing the previous minimum to become active.

## Java Code

```java
import java.util.*;

class SpecialStack {
    Stack<Integer> st = new Stack<>();
    Stack<Integer> minst = new Stack<>();

    public SpecialStack() {
    }

    public void push(int x) {
        st.push(x);

        if (minst.isEmpty() || x <= minst.peek()) {
            minst.push(x);
        }
    }

    public void pop() {
        if (st.isEmpty()) return;

        int removed = st.pop();

        if (removed == minst.peek()) {
            minst.pop();
        }
    }

    public int peek() {
        if (st.isEmpty()) return -1;
        return st.peek();
    }

    public boolean isEmpty() {
        return st.isEmpty();
    }

    public int getMin() {
        if (minst.isEmpty()) return -1;
        return minst.peek();
    }
}
```

## Complexity Analysis

| Operation | Time Complexity |
|---|---|
| Push | O(1) |
| Pop | O(1) |
| Peek | O(1) |
| IsEmpty | O(1) |
| GetMin | O(1) |

**Space Complexity:** `O(N)` — In the worst case, both stacks can store up to N elements.

## Key Concepts

- Stack
- Auxiliary Stack
- Minimum Element Tracking
- Stack Operations
- Duplicate Minimum Handling
``` id="spstack1"

**Commit message:**

```text
Implement special stack with constant time minimum retrieval
```

### Important interview point

Notice that you used:

```java
x <= minst.peek()
```

instead of:

```java
x < minst.peek()
```

The `<=` is important because duplicate minimum values must also be stored. Otherwise, popping one occurrence could incorrectly remove the current minimum.

**Your implementation supports O(1) time for all five operations.**
