# Find Lucky Integer in an Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers `arr`, a **lucky integer** is an integer that has a frequency in the array equal to its value.

Return *the largest **lucky integer** in the array*. If there is no **lucky integer** return `-1`.

 

Original
Java
 **Example 1:** 

```
Input: arr = [2,2,3,4]
Output: 2
Explanation: The only lucky number in the array is 2 because frequency[2] == 2.

```

 **Example 2:** 

```
Input: arr = [1,2,2,3,3,3]
Output: 3
Explanation: 1, 2 and 3 are all lucky numbers, return the largest of them.

```

 **Example 3:** 

```
Input: arr = [2,2,2,3,3]
Output: -1
Explanation: There are no lucky numbers in the array.

```

 

 **Constraints:** 

- `1 <= arr.length <= 500`
- `1 <= arr[i] <= 500`

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 46.41%)  
**Memory:** 44.9 MB (beats 18.11%)  
**Submitted:** 2026-12-23T16:32:43.725Z  

```java
class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int num : arr){
            hm.put(num, hm.getOrDefault(num, 0) + 1);
        }
        int result = -1;
        for(int num : hm.keySet()){
            if(num == hm.get(num))
                result = Math.max(result, num);
        }
        return result;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-lucky-integer-in-an-array/)