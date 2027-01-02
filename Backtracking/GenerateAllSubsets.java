
# Generate All Subsets of an Array

## Approach: Recursion + Backtracking

1. Create an empty result list to store all possible subsets.
2. Call the `backtrack()` function with index `0` and an empty current subset.
3. Add a copy of the current subset to the result list. This ensures that every possible subset is stored.
4. Run a loop from the current index to the last index of the array.
5. For every element:
   - **Choose:** Add the current element to the subset.
   - **Explore:** Recursively call `backtrack()` with `i + 1` to process the remaining elements.
   - **Backtrack:** Remove the last added element to explore other possible combinations.
6. Continue until all possible choices have been explored.
7. Return the result containing all subsets, including the empty subset.

## Java Code

```java
class Solution {
    public ArrayList<ArrayList<Integer>> subsets(int arr[]) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        backtrack(0, arr, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(int index, int[] arr,
                           ArrayList<Integer> curr,
                           ArrayList<ArrayList<Integer>> result) {

        // Add current subset
        result.add(new ArrayList<>(curr));

        for (int i = index; i < arr.length; i++) {

            // Choose
            curr.add(arr[i]);

            // Explore
            backtrack(i + 1, arr, curr, result);

            // Backtrack
            curr.remove(curr.size() - 1);
        }
    }
}
```

## Complexity Analysis

Let N be the number of elements in the array.

- **Time Complexity:** O(N × 2^N)
  - There are 2^N possible subsets.
  - Copying each subset can take up to O(N) time.

- **Auxiliary Space Complexity:** O(N)
  - The recursion depth and current subset can grow up to N.

- **Output Space Complexity:** O(N × 2^N)
  - All possible subsets are stored in the result list.

## Key Concepts

- Recursion
- Backtracking
- Subset Generation
- Choose → Explore → Backtrack
- ArrayList
- Recursive Tree
