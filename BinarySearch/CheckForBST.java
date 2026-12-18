
# Check for BST

## Approach: Recursion with Range Validation

1. Call the recursive function with the initial range `Long.MIN_VALUE` to `Long.MAX_VALUE`.
2. If the current node is `null`, return `true` because an empty tree is a valid BST.
3. Check whether the current node's value lies strictly within the allowed range:
   - If `root.data <= min` or `root.data >= max`, return `false`.
4. Recursively validate both subtrees:
   - **Left Subtree:** Values must be smaller than the current node. Update the maximum bound to `root.data`.
   - **Right Subtree:** Values must be greater than the current node. Update the minimum bound to `root.data`.
5. Return `true` only if both subtrees satisfy the BST property.

## Java Code

```java
class Solution {
    public boolean isBST(Node root) {
        return isRecursive(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean isRecursive(Node root, long min, long max) {
        if (root == null) {
            return true;
        }

        if (root.data <= min || root.data >= max) {
            return false;
        }

        return isRecursive(root.left, min, root.data)
            && isRecursive(root.right, root.data, max);
    }
}
```

## Complexity Analysis

Let `N` be the number of nodes in the binary tree.

- **Time Complexity:** `O(N)` – Each node is visited exactly once.
- **Auxiliary Space:** `O(H)` – Recursion stack, where `H` is the height of the tree.
  - Balanced tree: `O(log N)`
  - Skewed tree: `O(N)`

## Key Concepts

- Binary Search Tree (BST)
- Binary Tree
- Recursion
- Range Validation
- Long.MIN_VALUE and Long.MAX_VALUE
