# Square Divisors

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a positive integer **n**, count the divisors of **n** that are perfect squares.

A divisor d of n is considered valid if:

-   **d** divides **n**, and
-   **d** is a perfect square.

Return the count of such divisors.

 **Examples:** 

```
Input: 36
Output: 4
Explaination: The factors which are perfect square are 1, 4, 9 and 36.

``` ```
Input: 60
Output: 2
Explaination: The factors which are perfect squares are 1 and 4.
```

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T16:45:35.266Z  

```java
class Solution {
  public int squareFactor(int n) {
    // code here
    int sum = 0;
    for (long i = 1; i <= (int)Math.sqrt(n); i++) {
      if (n % (i * i) == 0)
        sum++;
    }
    return sum;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/square-divisors4319/1)