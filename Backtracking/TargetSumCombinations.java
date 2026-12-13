
# Target Sum Combinations

## Approach: Backtracking

1. Sort the array so duplicate elements appear together and we can skip repeated choices.
2. Start the recursive function with the target, starting index `0`, and an empty current combination.
3. If `target == 0`, add a copy of the current combination to the result.
4. Iterate from the current index:
   - Skip duplicate elements at the same recursion level.
   - Break if the current element is greater than the remaining target.
   - Add the current element to the combination.
   - Recursively search with the reduced target.
5. Pass `i` instead of `i + 1` so the same element can be selected multiple times.
6. Backtrack by removing the last selected element.

## Java Code

```java
class Solution {
    public ArrayList<ArrayList<Integer>> targetSumComb(int[] arr, int target) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        Arrays.sort(arr);

        solve(arr, target, 0, new ArrayList<>(), result);

        return result;
    }

    public void solve(int[] arr, int target, int index,
                      ArrayList<Integer> current,
                      ArrayList<ArrayList<Integer>> result) {

        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = index; i < arr.length; i++) {

            if (i > index && arr[i] == arr[i - 1]) {
                continue;
            }

            if (arr[i] > target) {
                break;
            }

            current.add(arr[i]);

            // Use i, not i + 1, because reuse is allowed
            solve(arr, target - arr[i], i, current, result);

            current.remove(current.size() - 1);
        }
    }
}
```

## Complexity Analysis

- **Time Complexity:** Exponential in the worst case, because multiple combinations may be explored. Sorting takes `O(N log N)`.
- **Auxiliary Space:** `O(T)` for the recursion stack and current combination, where `T` is the maximum number of selected elements.
- **Result Space:** Depends on the number and size of valid combinations.

## Key Concepts

- Backtracking
- Recursion
- Sorting
- Duplicate skipping
- Reuse of array elements
