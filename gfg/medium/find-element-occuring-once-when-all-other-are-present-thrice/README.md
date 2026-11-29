# Single in Array of Triples

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers  **arr[]**  where, every element appears thrice except for one which occurs once.
Find that element which occurs once.

 **Examples:** 

```
Input: arr[] = [1, 10, 1, 1]
Output: 10
Explanation: 10 occurs once in the array while the other element 1 occurs thrice.

```

```
Input: arr[] = [3, 2, 1, 34, 34, 1, 2, 34, 2, 1]
Output: 3
Explanation: All elements except 3 occurs thrice in the array.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T15:17:53.211Z  

```java
class Solution {
    public int getSingle(int[] arr) {
        // code here
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int num : arr){
            hm.put(num,hm.getOrDefault(num, 0) + 1);
        }
        for(int num : arr){
            if(hm.get(num) == 1){
                return num;
            }
        }
        return 0;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-element-occuring-once-when-all-other-are-present-thrice/1)