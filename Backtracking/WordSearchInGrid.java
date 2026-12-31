
# Word Search in Grid

## Approach: DFS + Backtracking

1. Traverse every cell of the matrix to find a possible starting position for the word.
2. For each cell, call the DFS function with the current word index set to `0`.
3. Check whether the current position is within the matrix boundaries and whether its character matches the required character.
4. If the complete word has been matched, return `true`.
5. Temporarily mark the current cell as visited using `'#'` to prevent revisiting it in the same path.
6. Explore the four adjacent directions using recursive DFS calls:
   - Down
   - Up
   - Right
   - Left
7. If any direction finds the complete word, return `true`.
8. Restore the original character after exploration. This step is called backtracking.
9. If no path matches the word, return `false`.

## Java Code

```java
class Solution {
    public boolean isWordExist(char[][] mat, String word) {

        int n = mat.length;
        int m = mat[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (dfs(mat, word, i, j, 0))
                    return true;
            }
        }

        return false;
    }

    private boolean dfs(char[][] mat, String word,
                        int i, int j, int index) {

        if (index == word.length())
            return true;

        if (i < 0 || j < 0 ||
            i >= mat.length || j >= mat[0].length ||
            mat[i][j] != word.charAt(index))
            return false;

        char temp = mat[i][j];

        // Mark cell as visited
        mat[i][j] = '#';

        boolean found =
                dfs(mat, word, i + 1, j, index + 1) ||
                dfs(mat, word, i - 1, j, index + 1) ||
                dfs(mat, word, i, j + 1, index + 1) ||
                dfs(mat, word, i, j - 1, index + 1);

        // Restore original character
        mat[i][j] = temp;

        return found;
    }
}
```

## Complexity Analysis

Let R = rows, C = columns, and L = length of the word.

- **Time Complexity:** O(R × C × 3^L)
- **Auxiliary Space Complexity:** O(L), due to the recursive call stack.

## Key Concepts

- DFS
- Backtracking
- Recursion
- Matrix Traversal
- Visited Cell Tracking
- Four-Directional Search
```
