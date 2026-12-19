
# Quick Sort

## Approach: Divide and Conquer (Lomuto Partition)

1. Choose the last element of the array as the pivot.
2. Initialize `i = low - 1` to track the position of smaller elements.
3. Traverse the array from `low` to `high - 1`:
   - If `arr[j] <= pivot`, increment `i`.
   - Swap `arr[i]` and `arr[j]`.
4. After traversal, place the pivot at its correct sorted position by swapping `arr[i + 1]` and `arr[high]`.
5. Recursively sort the left and right partitions:
   - Left: `low` to `pivot - 1`
   - Right: `pivot + 1` to `high`
6. Stop recursion when `low >= high`.

## Java Code

```java
class Solution {
    public void quickSort(int[] arr, int low, int high) {

        if (low < high) {
            int pivot = partition(arr, low, high);

            quickSort(arr, low, pivot - 1);
            quickSort(arr, pivot + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] <= pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
```

## Complexity Analysis

Let `N` be the number of elements.

- **Best Case:** `O(N log N)` – Pivot divides the array into nearly equal partitions.
- **Average Case:** `O(N log N)`.
- **Worst Case:** `O(N²)` – Pivot repeatedly produces highly unbalanced partitions.
- **Auxiliary Space:** `O(log N)` average recursion stack; `O(N)` in the worst case.

## Key Concepts

- Quick Sort
- Divide and Conquer
- Lomuto Partition Scheme
- Pivot Selection
- In-place Sorting
- Recursion
