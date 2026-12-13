# Position with Repeated Even Selection

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Some people are standing in a queue at positions 1 to  **n**. In each round, people at even positions are selected to form a new queue. The same process is repeated on the new queue until only one person remains. Find the original position of the person who remains.

 **Examples:** 

```
Input: n = 5
Output: 4 
Explanation: The selected positions are 2, 4, and then 4.

```

```
Input: n = 9
Output: 8
Explanation: The selected positions are 2, 4, 6, 8, then 4, 8, and finally 8. 

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T16:02:01.980Z  

```java
class Solution {
  public int nthPosition(int n) {
    // code here
    int position = 1;
    while (position <= n) {
      position *= 2;
    }
    return position / 2;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/finding-position2223/1)