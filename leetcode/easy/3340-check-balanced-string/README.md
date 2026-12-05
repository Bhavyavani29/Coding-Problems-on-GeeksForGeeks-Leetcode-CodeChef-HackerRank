# Check Balanced String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a string `num` consisting of only digits. A string of digits is called  **balanced** if the sum of the digits at even indices is equal to the sum of digits at odd indices.

Return `true` if `num` is  **balanced**, otherwise return `false`.

 

 **Example 1:** 

 **Input:**  num = "1234"

 **Output:**  false

 **Explanation:** 

- The sum of digits at even indices is 1 + 3 == 4, and the sum of digits at odd indices is 2 + 4 == 6.
- Since 4 is not equal to 6, num is not balanced.

 **Example 2:** 

 **Input:**  num = "24123"

 **Output:**  true

 **Explanation:** 

- The sum of digits at even indices is 2 + 1 + 3 == 6, and the sum of digits at odd indices is 4 + 2 == 6.
- Since both are equal the num is balanced.

 

 **Constraints:** 

- 2 <= num.length <= 100
- num consists of digits only

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 23.67%)  
**Memory:** 42.7 MB (beats 96.90%)  
**Submitted:** 2026-12-05T16:58:23.109Z  

```java
class Solution {
    public boolean isBalanced(String num) {
        int evenSum = 0;
        int oddSum = 0;
        for (int i = 0; i < num.length(); i++) {
            int digit = num.charAt(i) - '0';
            if (i % 2 == 0) {
                evenSum += digit; 
            } 
            else {
                oddSum += digit; 
            }
        }
        return evenSum == oddSum;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-balanced-string/)