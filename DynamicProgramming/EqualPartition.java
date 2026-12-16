
# Equal Partition

## Approach: Recursion + Memoization (Top-Down DP)

1. Calculate the total sum of all array elements.
2. If the sum is odd, return `false` because it cannot be divided into two equal subsets.
3. Calculate the target as `sum / 2`.
4. Create a 2D DP array `dp[index][target]` to store previously computed results.
5. Use recursion to check whether a subset with the required target sum can be formed:
   - **Base Case 1:** If `target == 0`, return `true`.
   - **Base Case 2:** If all elements have been considered, return `false`.
   - **Take:** Include the current element if it does not exceed the remaining target.
   - **Not Take:** Skip the current element.
6. Store `take || notake` in the DP array to avoid recalculating states.

## Java Code

```java
class Solution {
    static Boolean[][] dp;

    static boolean equalPartition(int arr[]) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        if (sum % 2 != 0) {
            return false;
        }

        int target = sum / 2;

        dp = new Boolean[arr.length][target + 1];

        return solve(0, target, arr);
    }

    static boolean solve(int index, int target, int[] arr) {

        if (target == 0) return true;

        if (index == arr.length) return false;

        if (dp[index][target] != null) {
            return dp[index][target];
        }

        boolean take = false;

        if (arr[index] <= target) {
            take = solve(index + 1, target - arr[index], arr);
        }

        boolean notake = solve(index + 1, target, arr);

        dp[index][target] = take || notake;

        return dp[index][target];
    }
}
```

## Complexity Analysis

Let `N` be the number of elements and `S` be the total sum.

- **Time Complexity:** `O(N * S)` – There are at most `N * (S/2 + 1)` DP states, and each state takes constant time.
- **Auxiliary Space:** `O(N * S)` – For the memoization table.
- **Recursion Stack:** `O(N)` – Maximum recursion depth.

## Key Concepts

- Dynamic Programming
- Recursion
- Memoization
- 0/1 Subset Sum
- Pick / Not Pick Technique
```
