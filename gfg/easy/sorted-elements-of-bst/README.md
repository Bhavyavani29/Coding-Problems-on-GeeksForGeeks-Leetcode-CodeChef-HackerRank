# Sorted Elements Of BST

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the **root**  node of a Binary Search Tree (BST), Return the elements of the tree in sorted order.

 **Examples :** 

```
Input: root = [10, 5, 18, N, N, 12]

Output: [5, 10, 12, 18]
Explanation: The Sorted order of BST is 5, 10, 12, 18.
```

```
Input: root = [22, 12, 30, 8, 20]

Output: [8, 12, 20, 22, 30]
Explanation: The Sorted order of BST is 8, 12, 20, 22, 30.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T15:35:51.453Z  

```java
/*
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
  public ArrayList<Integer> getSortedOrder(Node root) {
    // Code here
    ArrayList<Integer> al = new ArrayList<>();
    bst(root, al);
    return al;
  }
  public void bst(Node root, ArrayList<Integer> al) {
    if (root == null)
      return;
    bst(root.left, al);
    al.add(root.data);
    bst(root.right, al);
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sorted-elements-of-bst/1)