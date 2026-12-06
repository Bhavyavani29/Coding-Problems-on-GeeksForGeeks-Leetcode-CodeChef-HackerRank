# Floor in BST

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a binary search tree and a number  **k**, find the greatest number in the binary search tree that is less than or equal to  **k**.

 **Note:**  If no such node value exists that is smaller than  *k*, then return **-1**.

 **Examples:** 

```
Input: root = [10, 7, 15, 2, 8, 11, 16],  k  =  14

Output: 11
Explanation: The greatest element in the tree which is less than or equal to 14, is 11.
```

```
Input: root = [5, 2, 12, 1, 3, 9, 21, N, N, N, N, N, N, 19, 25],  k  = 24

Output: 21
Explanation: The greatest element in the tree which is less than or equal to 24, is 21. 

```

```
Input: root = [5, 2, 12, 1, 3, 9, 21, N, N, N, N, N, N, 19, 25], k = 4

Output: 3
Explanation: The greatest element in the tree which is less than or equal to 4, is 3.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T16:20:30.801Z  

```java
/*
Definition for Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
  public int findMaxFork(Node root, int k) {
    // code here.
    return traversal(root, k, -1);
  }
  public int traversal(Node node, int k, int max) {
    if (node == null)
      return max;
    if (node.data <= k)
      max = Math.max(node.data, max);
    if (k > node.data)
      return traversal(node.right, k, max);
    else
      return traversal(node.left, k, max);
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/closest-neighbor-in-bst/1)