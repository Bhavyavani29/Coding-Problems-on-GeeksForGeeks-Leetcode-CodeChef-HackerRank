# Vowel or Not

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a character **ch** representing an English alphabet, determine whether it is a vowel or not.

 **Examples:** 

```
Input: ch = 'a'
Output: true
Explanation: 'a' is a vowel.
``` ```
Input: ch = 'Z'
Output: false
Explanation: 'Z' is not a vowel.
```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T16:04:27.514Z  

```java
class Solution {
    public boolean isVowel(char ch) {
        // code here
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
            return true;
        }
        else{
            return false;
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/vowel-or-not0831/1)