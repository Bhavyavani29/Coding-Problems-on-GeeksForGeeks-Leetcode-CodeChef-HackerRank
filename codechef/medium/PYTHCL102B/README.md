# PYTHCL102B

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### List insert

Listen

Another function that helps us add elements to a list is the INSERT() function.

While the APPEND() function adds elements to the end of the list, the INSERT() function allows us to specify the index where we want to insert the new element.

```
fruits = ["apple", "banana", "cherry"]
fruits.insert(1, "orange")
print(fruits) # Output: ["apple", "orange", "banana", "cherry"]

```

With the INSERT() function, we specify the position where we want to add the new item (using an index) and the item we want to add.

When we insert a new item into the list, it is placed at the specified position, and the rest of the items are shifted to the right to make room for it. In the example above, "ORANGE" is added at index 1, so "BANANA" and "CHERRY" are shifted to the right.

### Task
- You are given a list `colors` containing the items **`['red', 'green', 'blue']`**.
- You need to take two string inputs from the user in a single line:
- The inputs will be string variables that represents a `color`, named `color1` and `color2`.
- You need to insert **`color1`** at **index 0** and **`color2`** at **index 2** 
- Output the new list after insertion
### Sample 1:
Input
Output
```
black purple
```
```
['black', 'red', 'purple', 'green', 'blue']
```
### Explanation:

The new items black will be inserted at index 0 and purple will be inserted at index 2

### Sample 2:
Input
Output
```
cyan white
```
```
['cyan', 'red', 'white', 'green', 'blue']

```

## Solution

**Language:** Python  
**Runtime:** 0.01 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T16:39:38.928Z  

```py
# Solution as follows

colors = ['red', 'green', 'blue']
color1, color2 = input().split()

colors.insert(0, color1)
colors.insert(2, color2)

print(colors)
```

---

[View on CodeChef](https://www.codechef.com/problems/PYTHCL102B)