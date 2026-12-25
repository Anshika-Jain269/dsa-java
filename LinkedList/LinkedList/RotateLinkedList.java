
# Rotate a Linked List

## Approach: Find Length and Break the List

1. Handle edge cases: empty list, single-node list, or `k = 0`.
2. Traverse the linked list to calculate its length and find the last node (`tail`).
3. Reduce `k` using `k % len` to handle rotations greater than the list length.
4. If `k` becomes zero, return the original head.
5. Traverse to the kth node, which becomes the new tail.
6. Store the next node as the new head.
7. Connect the original tail to the original head to make the list circular.
8. Break the link after the new tail and return the new head.

## Java Code

```java
class Solution {
    public Node rotate(Node head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        int len = 1;
        Node tail = head;

        while (tail.next != null) {
            tail = tail.next;
            len++;
        }

        k = k % len;

        if (k == 0) {
            return head;
        }

        Node newTail = head;

        for (int i = 1; i < k; i++) {
            newTail = newTail.next;
        }

        Node newHead = newTail.next;

        tail.next = head;
        newTail.next = null;

        return newHead;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(N) — Finding the length and locating the new tail requires linear traversal.
- **Space Complexity:** O(1) — Only a constant number of pointers and variables are used.

## Key Concepts

- Singly Linked List
- Pointer Manipulation
- Linked List Traversal
- Modulo Operation
- Left Rotation
