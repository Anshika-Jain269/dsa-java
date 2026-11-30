
## Approach

1. Create a `HashMap` to store each product ID with its corresponding price.
2. Initialize `n`, `discount`, and `count` in the constructor.
3. In the `getBill()` method, iterate through the purchased products.
4. Calculate the total bill by multiplying each product's price by its purchased quantity.
5. Increment the customer count after calculating the bill.
6. If the customer count becomes equal to `n`, apply the discount to the current bill and reset the count to `0`.
7. Return the final bill.

## Java Code

```java
import java.util.*;

class Cashier {
    HashMap<Integer, Integer> map;
    int n;
    int discount;
    int count;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        map = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += (double) map.get(product[i]) * amount[i];
        }

        count++;

        if (count == n) {
            bill = bill * (100 - discount) / 100.0;
            count = 0;
        }

        return bill;
    }
}
```

## Complexity Analysis

Let:
- `P` = number of products in the constructor.
- `K` = number of different products purchased by a customer.

**Time Complexity:**
- Constructor: `O(P)` — inserting product prices into the HashMap.
- `getBill()`: `O(K)` — iterating through the purchased products. HashMap lookup takes `O(1)` on average.

**Space Complexity:** `O(P)` — storing product IDs and their prices in the HashMap.

## Key Concepts

- HashMap
- Array Traversal
- Basic Arithmetic
- Object-Oriented Programming
```

**Commit message:**

```text
Implement cashier system using HashMap
```

**Complexity reminder:** The discount is applied only to every `n`th customer's bill, not to all customers' bills. Your implementation handles this correctly.
