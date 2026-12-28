
# Maximum Non-Overlapping Intervals

## Approach: Greedy Algorithm (Sorting by Ending Time)

1. If the range list is empty, return `0`.
2. Sort the ranges in ascending order of their ending points.
3. If two ranges have the same ending point, sort them by their starting points.
4. Select the first range and initialize `count = 1`.
5. Store its ending point in the `end` variable.
6. Traverse the remaining ranges:
   - If the current range's starting point is greater than or equal to the previous selected range's ending point, select it.
   - Increment `count` and update `end`.
7. Return the total number of selected non-overlapping ranges.

## Java Code

```java
class Solution {
    public int maxNonOverlapping(ArrayList<ArrayList<Integer>> ranges) {

        if (ranges.isEmpty()) {
            return 0;
        }

        // Sort by ending point.
        // If ending points are equal, sort by starting point.
        ranges.sort((a, b) -> {
            int endCompare = Integer.compare(a.get(1), b.get(1));

            if (endCompare == 0) {
                return Integer.compare(a.get(0), b.get(0));
            }

            return endCompare;
        });

        int count = 1;
        int end = ranges.get(0).get(1);

        for (int i = 1; i < ranges.size(); i++) {

            if (ranges.get(i).get(0) >= end) {
                count++;
                end = ranges.get(i).get(1);
            }
        }

        return count;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(N log N)
  - Sorting takes O(N log N).
  - Traversing the ranges takes O(N).

- **Auxiliary Space Complexity:** O(log N) typically for sorting, depending on the sorting implementation.

## Key Concepts

- Greedy Algorithm
- Interval Scheduling
- Sorting with Custom Comparator
- Activity Selection
- Non-Overlapping Intervals
