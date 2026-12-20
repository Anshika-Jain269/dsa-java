
# Maximum Area of Rectangle in a Histogram

## Approach: Monotonic Stack

1. Use a stack to store the indices of histogram bars in increasing order of their heights.
2. Traverse the array from index `0` to `n`:
   - If the current height is greater than or equal to the height at the stack's top, push the current index.
   - Otherwise, pop the stack and calculate the rectangle area using the popped bar's height.
3. Calculate the width:
   - If the stack becomes empty, width = `i`.
   - Otherwise, width = `i - stack.peek() - 1`.
4. Update `maxArea` with the maximum calculated area.
5. When `i == n`, process all remaining bars in the stack. This ensures every bar gets evaluated.
6. Return the maximum area.

## Java Code

```java
class Solution {
    public static int getMaxArea(int arr[]) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int n = arr.length;

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || arr[stack.peek()] > arr[i])) {

                int height = arr[stack.pop()];

                int width;

                if (stack.isEmpty()) {
                    width = i;
                } else {
                    width = i - stack.peek() - 1;
                }

                maxArea = Math.max(maxArea, height * width);
            }

            stack.push(i);
        }

        return maxArea;
    }
}
```

## Complexity Analysis

- **Time Complexity:** `O(N)` – Every index is pushed and popped from the stack at most once.
- **Auxiliary Space:** `O(N)` – The stack can store up to N indices.

## Key Concepts

- Stack
- Monotonic Stack
- Histogram
- Largest Rectangle
- Next Smaller Element
- Efficient Area Calculation
