# Check Pairs of Equal Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array  **arr[]**, determine whether there exist two pairs of elements, (a, b) and (c, d), such that:

- a + b = c + d
- The four elements belong to four distinct indices in the array.

Return true if such pairs exist; otherwise, return false.

 **Examples:** 

```
Input: arr[] = [3, 4, 7, 1, 2, 9, 8] 
Output: true
Explanation: The pairs (3, 7) and (1, 9) have the same sum, i.e., 10. Since the pairs use four distinct elements, the output is true.
```

```
Input: arr[] = [65, 30, 7, 90, 1, 9, 8]
Output: false
Explanation: No two pairs of elements have the same sum. Therefore, the output is false.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T16:54:22.967Z  

```java
class Solution {
    public boolean findPairs(int arr[]) {
        Map<Integer, int[]> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];
                if (map.containsKey(sum)) {
                    int[] prev = map.get(sum);
                    if (prev[0] != i && prev[0] != j && prev[1] != i && prev[1] != j) {
                        return true;
                    }
                } 
                else {
                    map.put(sum, new int[]{i, j});
                }
            }
        }
        return false;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-equals-to-sum4006/1)