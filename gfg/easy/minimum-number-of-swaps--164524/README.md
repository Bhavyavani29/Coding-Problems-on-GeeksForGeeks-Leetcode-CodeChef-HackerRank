# Minimum Swaps to Make Identical

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given two binary strings  **s1**  and  **s2**  of equal length, and the task is to find the  **minimum**   **number** of swaps required to make them identical. The only allowed operation is swapping characters between the two strings (i.e., you can swap  **s1[i]**  with **s2[j]**, but not within the same string). If it is impossible to make the two strings equal through such swaps, return  **-1**.

 **Examples:** 

```
Input: s1 = "1100", s2 = "1111"
Output: 1
Explanation: Swap the character at index 2 of s1 with the character at index 3 of s2. After this swap both strings become "1110", so only 1 swap is needed.
```

```
Input: s1 = "00011", s2 = "11001"
Output: -1
Explanation: It is impossible to make both strings equal, so the answer is -1.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T16:59:08.413Z  

```java
class Solution {
  public int minSwaps(String s1, String s2) {
    // code here
    int count1 = 0;
    int count2 = 0;
    for (int i = 0; i < s1.length(); i++) {
      if (s1.charAt(i) == '0' && s2.charAt(i) == '1') {
        count1++;
      }
      if (s1.charAt(i) == '1' && s2.charAt(i) == '0') {
        count2++;
      }
    }
    int res = (count1 / 2) + (count2 / 2);
    if (count1 % 2 == 0 && count2 % 2 == 0) {
      return res;
    } else if ((count1 + count2) % 2 == 0) {
      return res + 2;
    }
    return -1;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-number-of-swaps--164524/1)