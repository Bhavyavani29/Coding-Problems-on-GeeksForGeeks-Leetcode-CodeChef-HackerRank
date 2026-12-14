# Number of Factors

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Find the number of factors for a given integer  **n**.

  **Examples:** 

```
Input: n = 5
Output: 2
Explanation: 5 has 2 factors 1 and 5
```

```
Input: n = 25
Output: 3
Explanation: 25 has 3 factors 1, 5, 25
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T09:38:32.568Z  

```java
class Solution {
  public int countFactors(int n) {
    // code here
    int countFactor = 0;
    for (int i = 1; i <= n; i++) {
      if (n % i == 0) {
        countFactor++;
      }
    }
    return countFactor;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/number-of-factors1435/1)