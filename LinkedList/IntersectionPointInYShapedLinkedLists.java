
## Approach: Two Pointer Technique

1. Initialize two pointers, `a` and `b`, at the heads of the two linked lists.
2. Traverse both lists simultaneously.
3. When pointer `a` reaches the end of the first list, redirect it to the head of the second list.
4. When pointer `b` reaches the end of the second list, redirect it to the head of the first list.
5. Continue moving both pointers until they meet.
6. If an intersection exists, both pointers meet at the intersection node.
7. If no intersection exists, both pointers eventually become `null`.

**Why does this work?**

Suppose the two linked lists have different lengths. By switching their starting heads after reaching the end, both pointers travel the same total distance:

- Pointer `a`: List 1 + List 2
- Pointer `b`: List 2 + List 1

Therefore, they either meet at the intersection node or both become `null`.

## Java Code

```java
class Solution {
    public Node intersectPoint(Node head1, Node head2) {
        if (head1 == null || head2 == null) return null;

        Node a = head1;
        Node b = head2;

        while (a != b) {
            a = (a == null) ? head1 : a.next;
            b = (b == null) ? head2 : b.next;
        }

        return a;
    }
}
```

## Complexity Analysis

**Time Complexity:** `O(N + M)`

- `N` = Length of the first linked list.
- `M` = Length of the second linked list.
- Each pointer traverses both linked lists at most once.

**Space Complexity:** `O(1)`

- Only two pointers are used.
- No extra data structure is required.

## Key Concepts

- Singly Linked List
- Two Pointer Technique
- Reference Comparison
- Constant Extra Space
```

**Commit message:**

```text
Find intersection point of two linked lists using two pointers
```

**Important interview point:** We use `a != b`, not `a.data != b.data`, because linked-list intersection means both pointers must refer to the **same node in memory**, not just nodes containing equal values.
