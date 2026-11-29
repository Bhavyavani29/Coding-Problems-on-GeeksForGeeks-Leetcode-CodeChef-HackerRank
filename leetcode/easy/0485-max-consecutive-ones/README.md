# Max Consecutive Ones

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a binary array `nums`, return  *the maximum number of consecutive* `1` *'s in the array*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,0,1,1,1]
Output: 3
Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.

```

 **Example 2:** 

```
Input: nums = [1,0,1,1,0,1]
Output: 2

```

 

 **Constraints:** 

- 1 <= nums.length <= 105
- nums[i] is either 0 or 1.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 99.00%)  
**Memory:** 51.9 MB (beats 87.06%)  
**Submitted:** 2026-11-29T15:24:29.493Z  

```java
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCount = 0;
        int currCount = 0;
        for(int num : nums){
            if(num == 1){
                currCount++;
            }
            else{
                maxCount = Math.max(currCount, maxCount);
                currCount = 0;
            }
        }
        return Math.max(currCount, maxCount);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/max-consecutive-ones/)