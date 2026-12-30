
# Merge Overlapping Intervals

## Approach: Greedy Algorithm + Sorting

1. Create an ArrayList named `result` to store the merged intervals.
2. If the input array is empty, return the empty result.
3. Sort the intervals in ascending order based on their starting points.
4. Initialize `start` and `end` using the first interval.
5. Traverse the remaining intervals:
   - If the current interval's starting point is less than or equal to the current ending point, merge the intervals by updating `end` using `Math.max()`.
   - Otherwise, add the previous merged interval to the result and initialize a new interval.
6. After completing the traversal, add the last merged interval to the result.
7. Return the merged intervals.

## Java Code

```java
class Solution {
    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        if (arr.length == 0) {
            return result;
        }

        // Sort intervals by starting point
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        int start = arr[0][0];
        int end = arr[0][1];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i][0] <= end) {
                // Merge overlapping intervals
                end = Math.max(end, arr[i][1]);
            } 
            else {
                // Store the previous merged interval
                ArrayList<Integer> temp = new ArrayList<>();
                temp.add(start);
                temp.add(end);
                result.add(temp);

                // Start a new interval
                start = arr[i][0];
                end = arr[i][1];
            }
        }

        // Add the last merged interval
        ArrayList<Integer> temp = new ArrayList<>();
        temp.add(start);
        temp.add(end);
        result.add(temp);

        return result;
    }
}
```

## Complexity Analysis

Let N be the total number of intervals.

- **Time Complexity:** O(N log N)
  - Sorting intervals takes O(N log N).
  - Traversing the intervals takes O(N).
  - Overall: O(N log N).

- **Auxiliary Space Complexity:** O(log N) typically for sorting, depending on the sorting implementation.
- **Output Space Complexity:** O(N) for storing the merged intervals.

## Key Concepts

- Greedy Algorithm
- Sorting
- Interval Merging
- ArrayList
- Two-Pointer Technique
- Custom Comparator
