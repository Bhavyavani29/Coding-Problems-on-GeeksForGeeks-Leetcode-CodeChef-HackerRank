# PYTHCL102E

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### List concatenation

Listen

We have learned about various operations we can perform on lists. Another simple operation you can do with lists is list concatenation.

When you use the addition operator on two lists, it combines them into one longer list, placing all the items from both lists together.

```
fruits1 = ["apple", "banana"]
fruits2 = ["cherry", "date"]
all_fruits = fruits1 + fruits2
print(all_fruits) # Output: ["apple", "banana", "cherry", "date"]

```

When we concatenate (combine) two lists using the + operator, it creates a new list that includes all the items from the first list followed by all the items from the second list.

### Task
- You are given two lists:
- **`list1`** containing items **`['Annihilate', 'Die for you', 'Am I dreaming', 'Burn the house down']`** 
- **`list2`** containing items **`['Hero', 'Maybe Man', 'Run', 'Enemy']`** 
- Concatenate the two lists and print the final list with all item from both the lists, **items of `list2` followed by items of `list1`**

## Solution

**Language:** Python  
**Runtime:** 0.01 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T16:41:20.609Z  

```py
# Solution as follows

list1 = ['Annihilate', 'Die for you', 'Am I dreaming', 'Burn the house down']
list2 = ['Hero', 'Maybe Man', 'Run', 'Enemy']

print(list2+list1)
```

---

[View on CodeChef](https://www.codechef.com/problems/PYTHCL102E)