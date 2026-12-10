# Merge Two BSTs

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the roots  **r1**  and  **r2**  of two Binary Search Trees (BSTs), merge the elements of both trees into a single sorted array and return it.

The returned array should contain all the elements from both BSTs, including duplicate values if they are present.

 **Examples:** 

```
Input: r1 = [3, 1, 5], r2 = [4, 2, 6]

Output: [1, 2, 3, 4, 5, 6]
Explanation: After merging and sorting the two BST we get [1, 2, 3, 4, 5, 6].
```

```
Input: r1 = [8, 2, 10, 1, N], r2 = [5, 3, N, 0, N] 

Output: [0, 1, 2, 3, 5, 8, 10]
Explanation: After merging and sorting the two BST we get [0, 1, 2, 3, 5, 8, 10].
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T15:23:49.929Z  

```java
/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;

    public Node(int val)
    {
        data = val;
        left = right = null;
    }
} */

class Solution {
  public ArrayList<Integer> merge(Node r1, Node r2) {
    // code here
    ArrayList<Integer> sortedList = new ArrayList<>();
    inOrderTraversal(r1, sortedList);
    inOrderTraversal(r2, sortedList);
    sortedList.sort(Integer::compareTo);
    return sortedList;
  }

  private void inOrderTraversal(Node root, ArrayList<Integer> sortedList) {
    if (root == null)
      return;
    inOrderTraversal(root.left, sortedList);
    sortedList.add(root.data);
    inOrderTraversal(root.right, sortedList);
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/merge-two-bst-s/1)