
## Approach: Three-Step Algorithm

1. **Find the Breakpoint:**
   - Start from the second-last index.
   - Move backwards while `arr[i] >= arr[i + 1]`.
   - This identifies the first position where the element is smaller than the next element.

2. **Find the Next Greater Element:**
   - If `i >= 0`, traverse from the last index backwards.
   - Find the first element greater than `arr[i]`.
   - Swap these two elements.

3. **Reverse the Remaining Elements:**
   - Reverse the subarray from `i + 1` to the last index.
   - This arranges the remaining elements in ascending order and gives the next lexicographically greater permutation.

**Important Case:**

If no breakpoint is found (`i < 0`), the array is in descending order. Reversing the entire array gives the smallest permutation.

## Java Code

```java
class Solution {
    public void nextPermutation(int[] arr) {
        int i = arr.length - 2;

        // Find the breakpoint
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        if (i >= 0) {
            int j = arr.length - 1;

            // Find the next greater element
            while (arr[j] <= arr[i]) {
                j--;
            }

            // Swap the elements
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        // Reverse the remaining elements
        int start = i + 1;
        int end = arr.length - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }
}
```

## Complexity Analysis

**Time Complexity:** `O(N)`
- Finding the breakpoint takes `O(N)` in the worst case.
- Finding the next greater element takes `O(N)`.
- Reversing the remaining subarray takes `O(N)`.

**Space Complexity:** `O(1)`
- The algorithm modifies the array in place.
- Only a few extra variables are used.

## Key Concepts

- Array Traversal
- Two Pointer Technique
- Swapping
- In-place Reversal
- Lexicographical Ordering
``` 

**Commit message:**

```text
Implement next permutation using in-place array operations
```

**Important interview point:** We reverse the suffix instead of sorting it because the suffix is already in descending order. Reversing it produces the smallest possible arrangement after the breakpoint, giving the immediate next permutation.
