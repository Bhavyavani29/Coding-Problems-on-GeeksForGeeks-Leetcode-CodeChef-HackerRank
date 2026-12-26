# Check for Perfect Power Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a positive integer **n**, determine whether it can be expressed in the form **x^y**, where **x** and **y** are integers, **x > 0**, and **y > 1**.

Return **true** if such integers x and y exist; otherwise, return **false**.

 **Examples:** 

```
Input: n = 8
Output: true
Explanation: 8 can be expressed as 23.
``` ```
Input: n = 7
Output: false 
Explanation: There do not exist integers x > 0 and y > 1 such that 7 = xy.
```

 **Constraints:** 1 ≤ n ≤ 104

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T16:41:34.092Z  

```java
class Solution {
  public boolean checkPower(int n) {
    // code here
    if (n == 1)
      return true;
    for (int i = 2; i <= Math.sqrt(n); i++) {
      int m = 1;
      if (n % i == 0) {
        for (int j = 1; j <= n / 2; j++) {
          m *= i;
          if (m == n)
            return true;
        }
      }
    }
    return false;
  }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-if-a-number-can-be-expressed-as-xy1606/1)