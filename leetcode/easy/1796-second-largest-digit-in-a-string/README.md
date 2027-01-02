# Second Largest Digit in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an alphanumeric string `s`, return *the **second largest** numerical digit that appears in* `s` *, or* `-1` *if it does not exist*.

An **alphanumeric** string is a string consisting of lowercase English letters and digits.

 

Original
Java
 **Example 1:** 

```
Input: s = "dfa12321afd"
Output: 2
Explanation: The digits that appear in s are [1, 2, 3]. The second largest digit is 2.

```

 **Example 2:** 

```
Input: s = "abc1111"
Output: -1
Explanation: The digits that appear in s are [1]. There is no second largest digit. 

```

 

 **Constraints:** 

- `1 <= s.length <= 500`
- `s` consists of only lowercase English letters and digits.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 82.64%)  
**Memory:** 43.4 MB (beats 10.16%)  
**Submitted:** 2027-01-02T16:16:21.706Z  

```java
class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> hs = new HashSet<>();
        char[] ch = s.toCharArray();
        for (char str : ch) {
            if (Character.isDigit(str)) {
                hs.add(str - '0');
            }
        }
        if (hs.size() < 2)
            return -1;
        int first = -1, second = -1;
        for (int num : hs) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second) {
                second = num;
            }
        }
        return second;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/second-largest-digit-in-a-string/)