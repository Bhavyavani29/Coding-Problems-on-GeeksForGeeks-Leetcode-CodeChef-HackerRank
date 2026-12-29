# PYTHCL102A

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### List append

Listen

Great, now let's do some hands-on coding using the append() function.

To add an item to the end of a list, we use the append() function.

```
fruits = ["apple", "banana", "cherry"]
fruits.append("orange")
print(fruits) # Output: ["apple", "banana", "cherry", "orange"]

```

In the append() function, you provide the item you want to add, and it will be added to the end of the list.

### Task

You are given a list variable `numbers` `[1, 2, 3, 4, 5]` in the code editor. Take a integer user input and append it at the end of the list, then print the updated list.

### Sample 1:
Input
Output
```
18
```
```
[1, 2, 3, 4, 5, 18]

```
### Sample 2:
Input
Output
```
1
```
```
[1, 2, 3, 4, 5, 1]
```

## Solution

**Language:** Python  
**Runtime:** 0.01 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T16:39:21.884Z  

```py
# Solution as follows

num = int(input())
numbers = [1, 2, 3, 4, 5]
numbers.append(num)
print(numbers)
```

---

[View on CodeChef](https://www.codechef.com/problems/PYTHCL102A)