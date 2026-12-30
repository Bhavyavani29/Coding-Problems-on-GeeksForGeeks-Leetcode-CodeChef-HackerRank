# Elements Less Than K

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** and an integer **k**, return all elements of arr that are less than k. The elements in the returned vector should appear in the same order as in the original array. Note: If no element is less than k, return an empty vector.

 **Examples :** 

```
Input: arr[] = [5, 3, 6, 1, 3], k = 4
Output: 3 1 3
Explanation: The elements less than 4 are 3, 1, 3, and their original order is preserved.

``` ```
Input: arr[] = [5, 6, 7], k = 5
Output: []
Explanation: There is no element less than 5.
```

## Solution

**Language:** Java  
**Runtime:** 0.2 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T09:42:38.288Z  

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> elementsLessThanK(int[] arr, int k) {
        // code here
        ArrayList<Integer> result = new ArrayList<>();
        for(int i = 0;i < arr.length;i++){
            if(arr[i] < k){
                result.add(arr[i]);
            }
        }
        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/elements-less-than-k/1)