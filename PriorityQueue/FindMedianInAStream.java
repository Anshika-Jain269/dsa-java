
# Find Median in a Stream

## Approach: Two Heaps

1. Use two priority queues:
   - `left`: Max heap that stores the smaller half of the elements.
   - `right`: Min heap that stores the larger half of the elements.
2. Insert each incoming element into the appropriate heap:
   - If `left` is empty or the element is smaller than or equal to its maximum, insert into `left`.
   - Otherwise, insert into `right`.
3. Balance the heaps:
   - If `left` has more than one extra element, move its maximum to `right`.
   - If `right` has more elements, move its minimum to `left`.
4. Calculate the median:
   - If both heaps have equal sizes, take the average of their top elements.
   - Otherwise, the top element of `left` is the median.
5. Store each median in the result list.

## Java Code

```java
class Solution {
    public ArrayList<Double> getMedian(int[] arr) {
        PriorityQueue<Integer> left = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> right = new PriorityQueue<>();

        ArrayList<Double> result = new ArrayList<>();

        for (int x : arr) {

            if (left.isEmpty() || x <= left.peek()) {
                left.offer(x);
            } else {
                right.offer(x);
            }

            // Balance the heaps
            if (left.size() > right.size() + 1) {
                right.offer(left.poll());
            } 
            else if (right.size() > left.size()) {
                left.offer(right.poll());
            }

            // Calculate median
            if (left.size() == right.size()) {
                result.add(((long) left.peek() + right.peek()) / 2.0);
            } else {
                result.add((double) left.peek());
            }
        }

        return result;
    }
}
```

## Complexity Analysis

- **Time Complexity:** `O(N log N)` – Each element is inserted into a heap and may be moved between heaps. Each heap operation takes `O(log N)`.
- **Auxiliary Space:** `O(N)` – Both heaps can store up to N elements.
- **Result Space:** `O(N)` – Stores the median after every insertion.

## Key Concepts

- Priority Queue
- Max Heap
- Min Heap
- Two Heaps Technique
- Running Median
```

**Commit message:**
```text
Find running median using two heaps
```
