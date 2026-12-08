
## Approach: Prefix Sum + HashMap

1. Initialize `sum = 0` to maintain the running prefix sum.
2. Create a HashMap to store previously encountered prefix sums.
3. Initially, insert `0` into the HashMap because a prefix sum of zero means a zero-sum subarray exists from the beginning.
4. Traverse the array:
   - Add the current element to `sum`.
   - Check whether the current prefix sum already exists in the HashMap.
   - If it exists, return `true` because the difference between two equal prefix sums is zero.
   - Otherwise, store the current prefix sum in the HashMap.
5. If no repeated prefix sum is found, return `false`.

**Why does this work?**

If two prefix sums are equal:

`prefixSum[j] - prefixSum[i] = 0`

Therefore, the subarray between those positions has a sum of zero.

## Java Code

```java
import java.util.*;

class Solution {
    public boolean subArrayExists(int arr[]) {
        int sum = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (map.containsKey(sum)) {
                return true;
            }

            map.put(sum, i);
        }

        return false;
    }
}
```

## Complexity Analysis

**Time Complexity:** `O(N)` — We traverse the array once, and HashMap operations take `O(1)` average time.

**Space Complexity:** `O(N)` — In the worst case, the HashMap stores N distinct prefix sums.

## Key Concepts

- Prefix Sum
- HashMap
- Subarray
- Repeated Prefix Sum
- Running Sum
```

**Commit message:**

```text
Check for zero sum subarray using prefix sum and HashMap
```

### Important interview point

You don't need to store the frequency of prefix sums here. You only need to check whether a prefix sum has appeared before.

Your `map.put(0, 1)` handles the case where a zero-sum subarray starts at index `0`.

**Small improvement:** You could also use a `HashSet<Integer>` instead of a `HashMap`, because you only need to check whether a prefix sum exists, not retrieve its index.
