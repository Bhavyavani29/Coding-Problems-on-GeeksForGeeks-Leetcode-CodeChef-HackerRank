# Duplicates in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array **arr[]**, return a list containing all distinct elements that appear more than once in the array. The returned list must maintain the order in which these duplicate elements first appear in the original array.

 **Note:** Each duplicate element should appear exactly once in the result. If no duplicates exist return [-1].

 **Examples:** 

```
Input: arr[]= [1, 1, 2, 2]
Output: [1, 2]
Explanation: Both 1 and 2 appear more than once. The first appearance of 1 comes before the first appearance of 2.
``` ```
Input: arr[] = [2, 4, 1, 3, 4, 2, 2, 3]
Output: [2, 4, 3]
Explanation: The duplicate elements 2, 4, and 3 are returned in the order of their first appearance in the array.
```

## Solution

**Language:** Java  
**Runtime:** 0.22 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T16:05:11.599Z  

```java
class Solution {
  public List<Integer> findDuplicates(int[] arr) {
    // code here
    List<Integer> result = new ArrayList<>();
    HashMap<Integer, Integer> hm = new HashMap<>();
    for (int num : arr) {
      hm.put(num, hm.getOrDefault(num, 0) + 1);
    }
    for (int num : arr) {
      if (hm.get(num) > 1) {
        result.add(num);
        hm.put(num, 0);
      }
    }
    if (result.isEmpty()) {
      result.add(-1);
    }
    return result;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/unordered-set-find-duplicate/1)