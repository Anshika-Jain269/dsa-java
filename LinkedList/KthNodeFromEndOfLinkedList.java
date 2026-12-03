
## Approach: Two Pointer Technique

1. Initialize two pointers, `fast` and `slow`, at the head of the linked list.
2. Move the `fast` pointer `k` nodes ahead.
3. If `fast` becomes `null` before completing these moves, return `-1` because the linked list contains fewer than `k` nodes.
4. Move both pointers one step at a time until `fast` reaches `null`.
5. At this point, `slow` points to the kth node from the end.
6. Return `slow.data`.

**Why does this work?**

The `fast` pointer maintains a gap of `k` nodes ahead of the `slow` pointer. When `fast` reaches the end, `slow` reaches the kth node from the end.

## Java Code

```java
class Solution {
    public int getKthFromLast(Node head, int k) {
        Node fast = head;
        Node slow = head;

        // Move fast k steps ahead
        for (int i = 0; i < k; i++) {
            if (fast == null) return -1;
            fast = fast.next;
        }

        // Move both until fast reaches end
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        return slow.data;
    }
}
```

## Complexity Analysis

**Time Complexity:** `O(N)` — The fast and slow pointers traverse the linked list at most once.

**Space Complexity:** `O(1)` — Only two pointers are used.

## Key Concepts

- Singly Linked List
- Two Pointer Technique
- Fast and Slow Pointers
- Iterative Traversal
``` id="kthend1"

**Commit message:**

```text
Find kth node from end using two pointers
```

**Important interview point:** We move the fast pointer `k` steps first to maintain a gap of exactly `k` nodes between the two pointers. This allows us to find the kth node from the end in a single traversal.



