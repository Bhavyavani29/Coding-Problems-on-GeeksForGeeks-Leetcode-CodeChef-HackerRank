# Rotate Array Clockwise

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array **arr** [] of integers and an integer **k**. Your task is to **rotate** the array **k** times in the **clockwise direction**. In a single clockwise rotation, the last element of the array moves to the front, and all other elements shift one position to the right.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4, 5, 6], k = 2
Output: [5, 6, 1, 2, 3, 4]
Explanation: Rotating the array 2 times in clockwise gives the array [5, 6, 1, 2, 3, 4].
``` ```
Input: arr[] = [1, 2, 3, 4, 5], k = 4
Output: [2, 3, 4, 5, 1]
Explanation: Rotating the array [1, 2, 3, 4, 5] four times clockwise gives the array [2, 3, 4, 5, 1].
```

## Solution

**Language:** Java  
**Runtime:** 2.37 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T15:54:56.449Z  

```java
class Solution {
  public void rotateclockwise(int[] arr, int k) {
    // code here
    helper(arr, arr.length, k % arr.length);
  }
  public static void helperhelper(int[] arr, int start, int end) {
    while (start <= end) {
      int temp = arr[start];
      arr[start] = arr[end];
      arr[end] = temp;
      start++;
      end--;
    }
  }
  public static void helper(int[] arr, int n, int k) {
    helperhelper(arr, 0, n - 1);
    helperhelper(arr, 0, k - 1);
    helperhelper(arr, k, n - 1);
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/rotate-array-clockwise/1)