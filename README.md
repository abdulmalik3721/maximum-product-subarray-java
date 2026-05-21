# maximum-product-subarray-java
Optimized Java solution for the Maximum Product Subarray problem using Dynamic Programming with O(n) time complexity and O(1) space complexity.
<img width="1536" height="1024" alt="ChatGPT Image May 22, 2026, 01_46_45 AM" src="https://github.com/user-attachments/assets/697ee220-0339-4056-8a73-4005a981ab48" />


# Maximum Product Subarray in Java

A Java solution for the classic Maximum Product Subarray problem using an optimized dynamic programming approach.

## Problem Statement

Given an integer array `nums`, find the contiguous subarray within the array that has the largest product, and return that product.

### Example

Input:
[2,3,-2,4]

Output:
6

Explanation:
[2,3] has the largest product = 6

---

## Approach

This problem is solved using Dynamic Programming.

### Key Observation

- A negative number can turn the smallest product into the largest product.
- Therefore, we maintain:
  - `currentMax`
  - `currentMin`

Whenever a negative number appears:
- `currentMax` and `currentMin` are swapped.

---

## Algorithm

1. Initialize:
   - `currentMax`
   - `currentMin`
   - `result`

2. Traverse the array:
   - If current number is negative:
     - swap max and min
   - Update:
     - `currentMax`
     - `currentMin`
   - Update final result

3. Return result

---

## Time Complexity

O(n)

## Space Complexity

O(1)

---

## Java Code

```java
public class Product {

    public int maxProduct(int[] nums) {

        int currentMin = nums[0];
        int currentMax = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int num = nums[i];

            if (num < 0) {
                int temp = currentMax;
                currentMax = currentMin;
                currentMin = temp;
            }

            currentMax = Math.max(num, currentMax * num);
            currentMin = Math.min(num, currentMin * num);

            result = Math.max(result, currentMax);
        }

        return result;
    }
}

Author
Abdul Malik


GitHub: https://github.com/abdulmalik3721
LinkedIn: https://www.linkedin.com/in/abdul-malik3721/
