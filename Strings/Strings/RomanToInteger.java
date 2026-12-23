
# Roman Number to Integer

## Approach: Subtraction and Addition

1. Initialize `result = 0` to store the converted integer value.
2. Traverse the Roman numeral string character by character.
3. Convert the current Roman character into its integer value using the `valueOf()` helper method.
4. Compare the current character's value with the next character's value:
   - If the current value is smaller than the next value, subtract it from `result`.
   - Otherwise, add it to `result`.
5. Continue until all characters are processed.
6. Return the final integer value.

## Java Code

```java
class Solution {
    public int romanToInteger(String s) {
        int result = 0;

        for (int i = 0; i < s.length(); i++) {
            int value = valueOf(s.charAt(i));

            if (i + 1 < s.length() && value < valueOf(s.charAt(i + 1))) {
                result -= value;
            } else {
                result += value;
            }
        }

        return result;
    }

    private int valueOf(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
        }

        return 0;
    }
}
```

## Example

**Input:**
```text
s = "MCMIV"
```

| Character | Operation | Result |
|---|---|---:|
| M | +1000 | 1000 |
| C | -100 | 900 |
| M | +1000 | 1900 |
| I | -1 | 1899 |
| V | +5 | 1904 |

**Output:** `1904`

## Complexity Analysis

- **Time Complexity:** `O(N)` – Each character is visited once.
- **Auxiliary Space:** `O(1)` – Only a constant amount of extra space is used.

## Key Concepts

- Strings
- String Traversal
- Switch Statement
- Conditional Logic
- Roman Numeral Conversion
- Subtraction and Addition
