
# Longest Consecutive Sequence

## Approach: HashSet

1. Create a HashSet to store all array elements. This removes duplicates and provides average O(1) lookup.
2. Initialize `longest = 0` to store the maximum sequence length.
3. Traverse each unique element in the HashSet.
4. Check whether `num - 1` exists:
   - If it exists, the current number is not the start of a sequence.
   - If it does not exist, the current number is the start of a sequence.
5. Starting from `num`, continuously check whether the next consecutive number (`current + 1`) exists in the HashSet.
6. Increase `count` for every consecutive number found.
7. Update `longest` using `Math.max()`.
8. Return the longest sequence length.

## Java Code

```java
class Solution {
    public int longestConsecutive(int[] arr) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {

            if (!set.contains(num - 1)) {

                int current = num;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(N) average — Each element is inserted into the HashSet and each consecutive sequence is traversed from its starting element.
- **Space Complexity:** O(N) — HashSet stores up to N unique elements.

## Key Concepts

- HashSet
- Consecutive Sequence
- Duplicate Removal
- Average O(1) Lookup
- Start of Sequence Detection
- Greedy Approach
```
