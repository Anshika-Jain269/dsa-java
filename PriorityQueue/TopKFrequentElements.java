
# Top K Frequent Elements

## Approach: HashMap + Max Heap

1. Create a HashMap to store each element and its frequency.
2. Traverse the array and update the frequency of every element using `getOrDefault()`.
3. Create a PriorityQueue with a custom comparator:
   - Elements with higher frequencies get higher priority.
   - If two elements have the same frequency, the larger element gets higher priority.
4. Add all unique elements from the HashMap into the PriorityQueue.
5. Extract the top `k` elements using `poll()` and add them to the result list.
6. Return the result list.

## Java Code

```java
class Solution {
    public ArrayList<Integer> topKFreq(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Max heap
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {

            // Higher frequency gets higher priority
            if (!map.get(a).equals(map.get(b))) {
                return Integer.compare(map.get(b), map.get(a));
            }

            // If frequency is equal, larger number first
            return Integer.compare(b, a);
        });

        pq.addAll(map.keySet());

        ArrayList<Integer> result = new ArrayList<>();

        // Extract top k elements
        for (int i = 0; i < k; i++) {
            result.add(pq.poll());
        }

        return result;
    }
}
```

## Complexity Analysis

Let:
- N = Total number of elements in the array.
- U = Number of unique elements in the array.

- **Time Complexity:** O(N + U log U)
  - Frequency counting takes O(N).
  - Building the heap takes O(U) using `addAll()` with Java's PriorityQueue implementation.
  - Extracting the top k elements takes O(k log U).
  - Overall: O(N + U log U).

- **Auxiliary Space Complexity:** O(U)
  - HashMap stores U unique elements and their frequencies.
  - PriorityQueue stores U unique elements.
  - Result stores k elements.

## Key Concepts

- HashMap
- Frequency Counting
- PriorityQueue
- Max Heap
- Custom Comparator
- Greedy Selection
