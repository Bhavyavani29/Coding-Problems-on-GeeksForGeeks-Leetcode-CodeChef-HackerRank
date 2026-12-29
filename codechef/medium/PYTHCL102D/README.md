# PYTHCL102D

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### List pop

Listen

There's another function to help you remove items from a list. The POP() function lets you take an item out of the list, but you can choose whether to remove the last item or an item from a specific position.

- If you don't tell **`pop()`** which item to remove, it will take out the last item in the list.
```
fruits = ["apple", "banana", "cherry"]
fruits.pop()
print(fruits) # Output: ["apple", "banana"]

```
- You can also tell POP() which item to remove by giving it the position (index) of the item. For example, let's say you want to remove the item at index 1 (which is "banana"):
```
fruits = ["apple", "banana", "cherry"]
fruits.pop(1)
removed_fruit = fruits.pop(1)
print(removed_fruit) # Output: cherry
print(fruits) # Output: ["apple"]

```
- You call the POP() function and pass the index of the item you want to remove.
- The function removes the item at that position and returns it to you.

 **Note:** 

- If you use POP() without any arguments, it removes and returns the last item in the list.
- If you use POP() with an index, it removes and returns the item at that index.
- If the index you provide is out of range (like trying to remove an item from an empty list or an index that doesn't exist), you will get an error.

### Task
- You are given a list **`colors`** containing the items **`['black', 'blue', 'white', 'cyan', 'yellow', 'green']`**.
- Take an index as integer input from the user
- Use the pop function to remove the item at the index specified by the user
- Print the list after removal
### Sample 1:
Input
Output
```
1
```
```
['black', 'white', 'cyan', 'yellow', 'green']
```
### Sample 2:
Input
Output
```
3
```
```
['black', 'blue', 'white', 'yellow', 'green']
```

## Solution

**Language:** Python  
**Runtime:** 0.01 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T16:40:58.913Z  

```py
# Solution as follows

colors = ['black', 'blue', 'white', 'cyan', 'yellow', 'green']

index = int(input())
colors.pop(index)
print(colors)
```

---

[View on CodeChef](https://www.codechef.com/problems/PYTHCL102D)