
# Power of Two

## Approach: Iterative Division

1. If `n == 1`, return `true` because \(2^0 = 1\).
2. If `n == 0` or `n` is negative, return `false`.
3. Run a loop while `n > 1`:
   - Check whether `n` is divisible by `2`.
   - If not, return `false`.
   - Otherwise, divide `n` by `2`.
4. If the loop completes, return `true`.

## Java Code

```java
class Solution {
    public boolean isPowerofTwo(int n) {
        if(n==1){
            return true;
        } 
        if(n==0 || n<0){
            return false;
        }      
        while(n>1){
            if(n%2!=0){
                return false;
            }
            n=n/2;
        }
        return true;
    }
}
```

## Complexity Analysis

- **Time Complexity:** `O(log₂ N)` – The number is divided by 2 in each iteration.
- **Auxiliary Space:** `O(1)` – Constant extra space is used.

## Key Concepts

- Mathematics
- Iterative Approach
- Modulo Operator
- Integer Division
