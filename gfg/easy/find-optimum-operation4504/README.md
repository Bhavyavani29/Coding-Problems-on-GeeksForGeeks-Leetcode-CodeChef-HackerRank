# Minimum Operations to Reach n

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number  **n**. Find the minimum number of operations required to reach n starting from 0.

You have two operations available:

- Double the number
- Add one to the number

 **Examples:** 

```
Input: n = 8
Output: 4
Explanation: 0 + 1 = 1 --> 1 + 1 = 2 --> 2  *2 = 4 --> 4*  2 = 8.

```

```
Input: n = 7
Output: 5
Explanation: 0 + 1 = 1 --> 1 + 1 = 2 --> 1 + 2 = 3 --> 3 * 2 = 6 --> 6 + 1 = 7.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T16:42:52.014Z  

```java
class Solution {
  public int minOperation(int n) {
    // code here
    int dp[] = new int[n + 1];
    Arrays.fill(dp, Integer.MAX_VALUE);
    dp[1] = 1;
    for (int i = 2; i <= n; i++) {
      dp[i] = Math.min(dp[i - 1] + 1,
                       i / 2 * 2 == i ? dp[i / 2] + 1 : Integer.MAX_VALUE);
    }
    return dp[n];
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-optimum-operation4504/1)