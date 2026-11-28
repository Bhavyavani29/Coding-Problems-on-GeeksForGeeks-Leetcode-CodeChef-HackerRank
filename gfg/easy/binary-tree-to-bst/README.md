# Binary Tree to BST

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a Binary Tree, convert it to  **Binary Search Tree**  in such a way that keeps the original structure of Binary Tree intact.

  **Examples:** 

```
Input: 
       

Output: [1, 2, 3]
Explanation:
The converted BST will be 
        

```

```
Input:
             

Output: [2, 4, 7, 8, 10]
Explanation:
The converted BST will be

      

```

 **Constraints:** 
1 ≤ Number of nodes ≤ 105

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T16:01:54.402Z  

```java
/*Structure of the node class is
class Node
{
    int data;
    Node left, right;
    Node(int item){
        data = item;
        left = right = null;
    }
} */

class Solution {
  int index = 0;
  Node binaryTreeToBST(Node root) {
    List<Integer> nums = new ArrayList<>();
    dfs(nums, root);
    Collections.sort(nums);
    index = 0;
    updateBST(nums, root);
    return root;
  }
  public void dfs(List<Integer> nums, Node root) {
    if (root == null)
      return;
    nums.add(root.data);
    dfs(nums, root.left);
    dfs(nums, root.right);
  }
  public void updateBST(List<Integer> nums, Node root) {
    if (root == null)
      return;
    updateBST(nums, root.left);
    root.data = nums.get(index++);
    updateBST(nums, root.right);
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/binary-tree-to-bst/1)