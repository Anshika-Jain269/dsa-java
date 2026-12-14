
# Toeplitz Matrix

## Approach: Diagonal Comparison

1. Traverse the matrix starting from the second row and second column.
2. Compare each element `mat[i][j]` with its top-left diagonal element `mat[i-1][j-1]`.
3. If any pair is different, return `false`.
4. If all diagonal elements match, return `true`.

## Java Code

```java
class Solution {
    public boolean isToeplitz(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (mat[i][j] != mat[i - 1][j - 1]) {
                    return false;
                }
            }
        }

        return true;
    }
}
```

## Complexity Analysis

- **Time Complexity:** `O(m * n)` – Each matrix element is checked once.
- **Auxiliary Space:** `O(1)` – No extra data structure is required.

## Key Concepts

- 2D Arrays
- Matrix Traversal
- Diagonal Comparison
```
