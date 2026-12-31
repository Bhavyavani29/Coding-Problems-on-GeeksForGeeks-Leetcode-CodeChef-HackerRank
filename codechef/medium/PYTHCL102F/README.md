# PYTHCL102F

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### List String User Input

Listen

Imagine you want to create a list based on the items a user enters. Instead of hardcoding the list items, you can ask the user to provide them.

You can take a list of items from the user by using the INPUT() function and then splitting the input into individual items.

- Use the INPUT() function to read the user input items separated by spaces.
- Use the SPLIT() function to break the input string into individual items and store them in a list.
```
fruits = input().split()
print(fruits)

```

If the user enters:

```
apple banana cherry date

```

The SPLIT() function will break this input string into individual items based on the spaces and create a list like this:

```
print(fruits) # Output: ["apple", "banana", "cherry", "date"]

```
- **`User Input`** : The INPUT() function reads a line of text input from the user.
- **`Splitting the Input`** : The SPLIT() function, splits the input string at each space and returns a list of words.

 **Note** 

- When using **`input().split()`**, the input is read as a string by default. If you need to read integer inputs, you'll need to convert these string inputs into integers. We'll learn this in the next lesson

### Task
- Write a program that reads list of fruits separated by spaces as user input
- Store this list in a variable and print the list
### Sample 1:
Input
Output
```
mango peach grape orange
```
```
['mango', 'peach', 'grape', 'orange']
```
### Sample 2:
Input
Output
```
apple pineapple banana cherry date peach
```
```
['apple', 'pineapple', 'banana', 'cherry', 'date', 'peach']
```

## Solution

**Language:** Python  
**Runtime:** 0.01 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T10:06:59.779Z  

```py
# Solution as follows

fruits = input().split()
print(fruits)
```

---

[View on CodeChef](https://www.codechef.com/problems/PYTHCL102F)