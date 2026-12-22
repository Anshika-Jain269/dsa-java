
# Minimum Candies

## Approach: Greedy (Two Passes)

1. Create a `candy` array of size `n` and initialize every element to `1`, because each child must receive at least one candy.
2. **Left to Right Traversal:**
   - Compare each child's rating with the previous child's rating.
   - If `arr[i] > arr[i - 1]`, give the current child one more candy than the previous child.
3. **Right to Left Traversal:**
   - Compare each child's rating with the next child's rating.
   - If `arr[i] > arr[i + 1]`, update the current child's candies using `Math.max()` to ensure the left-to-right condition is also maintained.
4. Calculate the sum of all candies.
5. Return the total minimum number of candies required.

## Java Code

```java
class Solution {
    public int minCandy(int arr[]) {
        int n = arr.length;
        int[] candy = new int[n];

        Arrays.fill(candy, 1);

        // Left to right
        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[i - 1]) {
                candy[i] = candy[i - 1] + 1;
            }
        }

        // Right to left
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] > arr[i + 1]) {
                candy[i] = Math.max(candy[i], candy[i + 1] + 1);
            }
        }

        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += candy[i];
        }

        return sum;
    }
}
```

## Complexity Analysis

- **Time Complexity:** `O(N)` – Three linear traversals are performed.
- **Auxiliary Space:** `O(N)` – The candy array stores the number of candies assigned to each child.

## Key Concepts

- Greedy Algorithm
- Two-Pass Technique
- Array Traversal
- Rating Comparison
- `Math.max()`
