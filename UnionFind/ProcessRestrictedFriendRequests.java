
# Process Restricted Friend Requests

## Approach

1. Initialize two arrays:
   - `parent` to represent the parent of each person.
   - `rank` to maintain the rank of each set.
2. Initially, every person belongs to their own group, so set `parent[i] = i`.
3. Process each friend request:
   - Find the representative of both requested persons using the `find()` method.
   - If both representatives are the same, they are already friends, so accept the request.
4. Check all restrictions:
   - Find the representatives of both restricted persons.
   - If their representatives match the two groups involved in the current request, reject the request.
5. If no restriction is violated:
   - Merge both groups using the `union()` method.
   - Mark the request as accepted.
6. Use **Path Compression** in `find()` to make future representative lookups faster.
7. Use **Union by Rank** in `union()` to keep the DSU tree balanced.
8. Return the boolean result array.

## Java Code

```java
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(parent, requests[i][0]);
            int v = find(parent, requests[i][1]);

            if (u == v) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] restriction : restrictions) {
                int x = find(parent, restriction[0]);
                int y = find(parent, restriction[1]);

                if ((x == u && y == v) || (x == v && y == u)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(parent, rank, u, v);
                result[i] = true;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }

    private void union(int[] parent, int[] rank, int u, int v) {
        if (rank[u] < rank[v]) {
            parent[u] = v;
        } else if (rank[u] > rank[v]) {
            parent[v] = u;
        } else {
            parent[v] = u;
            rank[u]++;
        }
    }
}
```

## Complexity Analysis

Let:
- `n` = number of people.
- `r` = number of restrictions.
- `q` = number of friend requests.

- **Time Complexity:** O(n + q × r × α(n)) — Initializing DSU takes O(n). Each request checks up to `r` restrictions, and each DSU operation takes nearly constant amortized time, represented by the inverse Ackermann function α(n).
- **Space Complexity:** O(n + q) — The parent and rank arrays require O(n) space, and the result array requires O(q) space.

## Key Concepts

- Disjoint Set Union (DSU)
- Union-Find
- Path Compression
- Union by Rank
- Graph Connectivity
- Constraint Checking

## Commit Message

`Implement restricted friend requests using disjoint set union`
