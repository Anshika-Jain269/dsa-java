
# Maximum Circular Subarray Sum

## Approach: Kadane's Algorithm (Maximum and Minimum Subarray)

1. Initialize variables to track:
   - `summax`: Maximum subarray sum.
   - `currmax`: Current maximum subarray sum.
   - `summin`: Minimum subarray sum.
   - `currmin`: Current minimum subarray sum.
   - `totalsum`: Sum of all array elements.
2. Traverse the array:
   - Calculate the total sum.
   - Update `currmax` using Kadane's algorithm to find the maximum subarray sum.
   - Update `currmin` to find the minimum subarray sum.
   - Update `summax` and `summin` accordingly.
3. Calculate the maximum circular sum:
   - `circularmax = totalsum - summin`
   - This removes the minimum-sum subarray and takes the remaining elements as the circular subarray.
4. Calculate the final answer by taking the maximum of `summax` and `circularmax`.
5. Handle the all-negative case separately because removing the minimum subarray would result in an invalid empty subarray.
6. Return the maximum circular subarray sum.

## Java Code

```java
class Solution {
    public int maxCircularSum(int arr[]) {
        int summax = arr[0];
        int currmax = 0;
        int summin = arr[0];
        int currmin = 0;
        int totalsum = 0;
        boolean allnegative = true;

        for (int i = 0; i < arr.length; i++) {
            totalsum += arr[i];

            if (arr[i] >= 0) allnegative = false;

            currmax = Math.max(arr[i], arr[i] + currmax);
            summax = Math.max(summax, currmax);

            currmin = Math.min(arr[i], currmin + arr[i]);
            summin = Math.min(summin, currmin);
        }

        int circularmax = totalsum - summin;
        int ans = Math.max(summax, circularmax);

        if (allnegative) return summax;

        return ans;
    }
}
```

## Complexity Analysis

- **Time Complexity:** `O(N)` – The array is traversed once.
- **Auxiliary Space:** `O(1)` – Only a constant number of variables are used.

## Key Concepts

- Kadane's Algorithm
- Circular Array
- Maximum Subarray Sum
- Minimum Subarray Sum
- Array Traversal
- Edge Case Handling
```

**Commit message:**
```text
Find maximum circular subarray sum using Kadane's algorithm
```

**Important:** The all-negative condition prevents an empty circular subarray from being considered as the answer.
