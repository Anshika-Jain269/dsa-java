
## Approach: Iterative Traversal

1. Check if the node to be deleted is the first node (`x == 1`).
   - If yes, return `head.next` because the second node becomes the new head.
2. Initialize a pointer `curr` at the head.
3. Traverse the linked list until `curr` reaches the node just before position `x`.
4. Update `curr.next` to `curr.next.next`, skipping the node at position `x`.
5. Return the original head.

## Java Code

```java
class Solution {
    Node deleteNode(Node head, int x) {
        // If we need to delete the first node
        if (x == 1) {
            return head.next;
        }

        Node curr = head;

        // Reach the node just before position x
        for (int i = 1; i < x - 1; i++) {
            curr = curr.next;
        }

        // Delete the xth node
        curr.next = curr.next.next;

        return head;
    }
}
```

## Complexity Analysis

**Time Complexity:** `O(N)` — In the worst case, we traverse the linked list to reach the node before position `x`.

**Space Complexity:** `O(1)` — Only one extra pointer (`curr`) is used.

## Key Concepts

- Singly Linked List
- Iterative Traversal
- Node Deletion
- Pointer Manipulation
``` id="q8p2lm"

**Commit message:**

```text
Delete node at a given position in a linked list
```

**Important:** This implementation assumes that `head` is not `null` and that position `x` is valid, as guaranteed by the usual GFG problem constraints.
