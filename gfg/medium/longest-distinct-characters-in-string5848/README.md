# Longest Substring with Distinct Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string **s**, find the length of the longest substring with all distinct characters. 

 **Examples:** 

```
Input: s = "geeksforgeeks"
Output: 7
Explanation: "eksforg" is the longest substring with all distinct characters.

``` ```
Input: s = "aaa"
Output: 1
Explanation: "a" is the longest substring with all distinct characters.

``` ```
Input: s = "abcdefabcbb"
Output: 6
Explanation: The longest substring with all distinct characters is "abcdef", which has a length of 6.
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T16:39:05.208Z  

```java
class Solution {
  public int longestUniqueSubstr(String s) {
    // code here
    int n = s.length();
    int res = 0, l = 0, r = 0;
    HashMap<Character, Boolean> hm2 = new HashMap<>();
    while (r < n) {
      while (hm2.getOrDefault(s.charAt(r), false) == true) {
        hm2.put(s.charAt(l), false);
        l++;
      }
      hm2.put(s.charAt(r), true);
      int len = r - l + 1;
      if (len > res)
        res = len;
      r++;
    }
    return res;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-distinct-characters-in-string5848/1)