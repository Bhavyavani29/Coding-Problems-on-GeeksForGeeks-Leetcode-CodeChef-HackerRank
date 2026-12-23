# Lucky Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number n, find if it is Lucky. A number is called Lucky if all its sub-numbers (formed using contiguous digits) have distinct digit products. The digit product of a number is the product of all its digits.

 **Note** :  For a number with d digits, there are d*(d+1)/2 sub-numbers.

 **Examples:** 

```
Input: n = 324
Output: true
Explanation: Sub-numbers are 3, 2, 4, 32, 24, 324 with digit products : 3, 2, 4, 6, 8, 24 - all distinct, so it is Lucky.
``` ```
Input: n = 323
Output: false
Explanation: Sub-numbers 32 and 23 both have digit product 6 - not distinct, so it is not Lucky.
```

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T16:18:27.671Z  

```java
class Solution {
    public boolean isLuckyOrNot(int n) {
        // code here
        String s = String.valueOf(n);
        HashSet <Long> hs = new HashSet<>();
        int N = s.length();
        for(int i = 0;i < N;i++){
            long product = 1;
            for(int j = i;j < N;j++){
                int num = s.charAt(j) - '0';
                product = product * num;
                if(hs.contains(product))
                    return false;
                hs.add(product);
            }
        }
        return true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/lucky-number0707/1)