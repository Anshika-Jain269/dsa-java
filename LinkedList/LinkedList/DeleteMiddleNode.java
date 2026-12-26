
# Delete Middle Node of a Linked List

## Approach: Slow and Fast Pointer

1. Handle edge cases:
   - If the list is empty, return `null`.
   - If the list contains only one node, return `null`.
2. Initialize three pointers:
   - `slow` points to the head.
   - `fast` points to the head.
   - `prev` tracks the node before `slow`.
3. Move `slow` one step and `fast` two steps in each iteration.
4. Update `prev` before moving `slow`.
5. When `fast` reaches the end, `slow` points to the middle node.
6. Delete the middle node by connecting `prev.next` to `slow.next`.
7. Return the original head.

## Java Code

```java
class Solution {
    public Node deleteMid(Node head) {

        if (head == null || head.next == null) {
            return null;
        }

        Node slow = head;
        Node fast = head;
        Node prev = null;

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        prev.next = slow.next;

        return head;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(N) — Fast and slow pointers traverse the linked list in a single pass.
- **Space Complexity:** O(1) — Only three pointers are used.

## Key Concepts

- Singly Linked List
- Slow and Fast Pointer Technique
- Middle Node Detection
- Pointer Manipulation
- Node Deletion
```
