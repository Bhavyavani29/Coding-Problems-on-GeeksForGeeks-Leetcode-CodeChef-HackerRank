# Number of digits in nth Fibonacci

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number **n**, find the number of digits in the nth Fibonacci Number.

 **Examples:** 

```
Input: n = 5
Output: 1
Explanation: 5th fibonacci number is 5 which contains only one digit

``` ```
Input: n = 12
Output: 3
Explanation: 12th fibonacci number is 144 which contains three digits 
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T15:55:59.918Z  

```java
class Solution {
  public int noOfDigits(int n) {
    // code here
    if (n == 1) {
      return 1;
    }
    double phi = (1 + Math.sqrt(5)) / 2.0;
    double digits = n * Math.log10(phi) - Math.log10(Math.sqrt(5));
    return (int)Math.floor(digits) + 1;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/number-of-digits2559/1)