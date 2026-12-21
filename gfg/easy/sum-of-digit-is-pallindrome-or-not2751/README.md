# Palindrome Digit Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number  **n**. Return **true** if the digit sum(or sum of digits) of n is a Palindrome number otherwise **false**. A Palindrome number is a number that stays the same when reversed

 **Examples:** 

```
Input: n = 56
Output: true
Explanation: The digit sum of 56 is 5+6 = 11. Since, 11 is a palindrome number.Thus, answer is true.
``` ```
Input: n = 98
Output: false
Explanation: The digit sum of 98 is 9+8 = 17. Since 17 is not a palindrome,thus, answer is false.
```

 **Constraints:** 1 ≤ n ≤ 109

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T16:44:14.916Z  

```java
class Solution {
  boolean isDigitSumPalindrome(int n) {
    // code here
    int sum = 0;
    while (n != 0) {
      int digit = n % 10;
      sum += digit;
      n = n / 10;
    }
    int target = sum;
    int rev = 0;
    while (sum > 0) {
      int d = sum % 10;
      rev = rev * 10 + d;
      sum /= 10;
    }
    return target == rev;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-digit-is-pallindrome-or-not2751/1)