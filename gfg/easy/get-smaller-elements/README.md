# Get Smaller in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[],** return all the elements which are less than a given value **target**. The order of returned smaller elements should be according their appearance in the input array. 

 **Examples:** 

```
Input: arr[] = [54, 43, 2, 1, 5], target = 7
Output: 2 1 5
Explanation: 2, 1, 5 are smaller than 7.
``` ```
Input: arr[] = [324, 5, 2, 2, 3], target = 3
Output: 2 2
Explanation: 2, 2 are smaller than 3.
```

## Solution

**Language:** Java  
**Runtime:** 0.72 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T16:06:25.501Z  

```java
class Solution {
    public ArrayList<Integer> getSmaller(int arr[], int target) {
        // code here
        ArrayList<Integer> result = new ArrayList<>();
        for(int num : arr){
            if(num < target){
                result.add(num);
            }
        }
        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/get-smaller-elements/1)