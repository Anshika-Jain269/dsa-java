
# Sudoku Solver

## Approach: Backtracking + Recursion

1. Start by calling the `solve()` function from `solveSudoku()`.
2. Traverse the entire 9×9 matrix to find an empty cell, represented by `0`.
3. For every empty cell, try numbers from `1` to `9`.
4. Before placing a number, call the `isSafe()` function to check three conditions:
   - **Row Check:** Ensure the number does not already exist in the current row.
   - **Column Check:** Ensure the number does not already exist in the current column.
   - **3×3 Box Check:** Ensure the number does not already exist in the corresponding 3×3 subgrid.
5. If the number is valid:
   - Place the number in the empty cell.
   - Recursively call `solve()` to solve the remaining Sudoku.
6. If the recursive call returns `true`, the Sudoku is solved.
7. Otherwise, undo the placement by setting the cell back to `0`. This is called backtracking.
8. If no number from `1` to `9` works, return `false`.
9. If no empty cells remain, return `true` because the Sudoku is solved.

## Java Code

```java
class Solution {

    public void solveSudoku(int[][] mat) {
        solve(mat);
    }

    // Backtracking function
    private boolean solve(int[][] mat) {

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {

                // Find empty cell
                if (mat[row][col] == 0) {

                    // Try numbers from 1 to 9
                    for (int num = 1; num <= 9; num++) {

                        if (isSafe(mat, row, col, num)) {

                            // Place number
                            mat[row][col] = num;

                            // Recursive call
                            if (solve(mat)) {
                                return true;
                            }

                            // Backtrack
                            mat[row][col] = 0;
                        }
                    }

                    // No number fits here
                    return false;
                }
            }
        }

        // Sudoku solved
        return true;
    }

    // Check whether placing a number is safe
    private boolean isSafe(int[][] mat, int row, int col, int num) {

        // Check row
        for (int c = 0; c < 9; c++) {
            if (mat[row][c] == num) {
                return false;
            }
        }

        // Check column
        for (int r = 0; r < 9; r++) {
            if (mat[r][col] == num) {
                return false;
            }
        }

        // Check 3x3 box
        int boxStartRow = (row / 3) * 3;
        int boxStartCol = (col / 3) * 3;

        for (int r = boxStartRow; r < boxStartRow + 3; r++) {
            for (int c = boxStartCol; c < boxStartCol + 3; c++) {

                if (mat[r][c] == num) {
                    return false;
                }
            }
        }

        return true;
    }
}
```

## Complexity Analysis

Let N = 9, the size of the Sudoku grid.

- **Time Complexity:** O(9^(N×N)) as a theoretical upper bound, because each empty cell can have up to 9 possible choices. The validity checks take constant time because the grid size is fixed at 9×9.
- **Auxiliary Space Complexity:** O(N×N) in the worst case due to the recursion stack, where N = 9.

## Key Concepts

- Backtracking
- Recursion
- 2D Arrays
- Constraint Checking
- Row and Column Traversal
- 3×3 Subgrid Validation
```
