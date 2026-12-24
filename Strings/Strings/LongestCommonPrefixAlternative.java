
# Longest Common Prefix (Alternative Approach)

## Approach: Prefix Reduction Using startsWith()

1. Check if the array is `null` or empty. If yes, return an empty string.
2. Initialize `prefix` with the first string.
3. Traverse the remaining strings:
   - Check whether the current string starts with `prefix` using `startsWith()`.
   - If not, remove the last character from `prefix`.
   - Repeat until a common prefix is found.
4. If the prefix becomes empty, return an empty string.
5. Return the final common prefix.

## Java Code

```java
class Solution {
    public String longestCommonPrefix(String arr[]) {

        if (arr == null || arr.length == 0) {
            return "";
        }

        String prefix = arr[0];

        for (int i = 1; i < arr.length; i++) {

            while (!arr[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);

                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }

        return prefix;
    }
}
```

## Complexity Analysis

- **Time Complexity:** `O(N × M²)` in the worst case.
- **Auxiliary Space:** `O(M)` for the prefix string.

## Key Concepts

- Strings
- Prefix Matching
- `startsWith()`
- `substring()`
- String Traversal
