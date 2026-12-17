# Last Duplicate in Sorted

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a sorted array **arr[]** that may contain duplicate elements. Your task is to find the index of the last occurrence of any duplicate element and return the **index** along with the **value** of that element. If no duplicate element is found, return **[-1, -1]**.

 **Examples :** 

```
Input: arr[] = [1, 5, 5, 6, 6, 7]
Output: [4, 6]
Explanation: Last duplicate element is 6 having index 4.
``` ```
Input: arr[] = [1, 2, 3, 4, 5]
Output: [-1, -1]
Explanation: No duplicate elements are present in the array.

```

## Solution

**Language:** Java  
**Runtime:** 0.26 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T17:55:59.851Z  

```java
class Solution {
    public int[] dupLastIndex(int[] arr) {
        // Complete the function
        int[] result = new int[2];
        result[0] = -1;
        result[1] = -1;
        int n = arr.length;
        for(int i = n - 1;i >= 1;i--){
            if(arr[i] == arr[i - 1]){
                result[0] = i;
                result[1] = arr[i];
                break;
            }
        }
        return result;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/last-duplicate-element-in-a-sorted-array5539/1)