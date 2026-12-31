# PYTHCL102G

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### List Integer User Input

Listen

If you want to take a list of numbers as input, you need to convert each input from a string to an integer.

Here’s how you can achieve that:

- **`Read User Input`** : When you need to input a series of numbers, each number is initially read as a string.
- To use these numbers in numerical operations, you must convert them from strings to integers.
- **`Convert to Integers`** : Use the MAP() function to apply the INT() function to each item, converting them from strings to integers.
- **`Create a List`** : LIST() function collects these elements into a list.
- This list of integer values is stored inside a variable
```
numbers = list(map(int, input().split()))

```

If the user enters:

```
1 2 3 4 5

```

The MAP() function will convert each item from a string to an integer, and LIST() will create a list of these numbers:

```
print(numbers) # Output: [1, 2, 3, 4, 5]

```

### Task
- Write a program to read a list of integers as input
- Use slicing to print the the list in reverse
### Sample 1:
Input
Output
```
1 2 3 4
```
```
[4, 3, 2, 1]
```
### Sample 2:
Input
Output
```
34 56 78 29 83
```
```
[83, 29, 78, 56, 34]

```

## Solution

**Language:** Python  
**Runtime:** 0.01 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T10:07:15.403Z  

```py
# Solution as follows

numbers = list(map(int, input().split()))
print(numbers[::-1])
```

---

[View on CodeChef](https://www.codechef.com/problems/PYTHCL102G)