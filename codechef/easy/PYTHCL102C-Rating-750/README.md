# PYTHCL102C - Rating 750

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### List remove

Listen

We learned how to add items to a list, and now we'll see how to remove items. To remove an item, we use the remove() function. This function removes the first occurrence of the specified item from the list.

```
fruits = ["apple", "banana", "cherry", "banana"]
fruits.remove("banana")
print(fruits) # Output: ["apple", "cherry", "banana"]

```

Here's how it works:

- You call the remove() function and pass the item you want to remove.
- The function searches for the first occurrence of that item in the list.
- Once it finds the item, it removes it from the list.
- In the example above, the first occurrence of BANANA is removed, leaving the list as `["apple", "cherry", "banana"]`.

 **Note** :

- If the item you want to remove is not in the list, the remove() function will give you an error.
- The remove() function only removes the first occurrence of the item, so if the item appears multiple times, only the first one will be removed.

### Task
- You are given a list **`random`** containing the items **`['beetroot', 'horlicks', 'pineapple', 'peanuts', 'beetroot', 'horlicks', 'peanuts', 'apple']`**.
- Take the name of any item as string user input to remove from the list.
- Use the remove function to remove the user entered item from the list
- Print the list after removal
### Sample 1:
Input
Output
```
horlicks
```
```
['beetroot', 'pineapple', 'peanuts', 'beetroot', 'horlicks', 'peanuts', 'apple']
```
### Explanation:

The first occurrence of horlicks at index 1 will be removed

### Sample 2:
Input
Output
```
peanuts
```
```
['beetroot', 'horlicks', 'pineapple', 'beetroot', 'horlicks', 'peanuts', 'apple']
```
### Explanation:

The first occurrence of peanuts at index 3 will be removed

## Solution

**Language:** Python  
**Runtime:** 0.01 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T16:40:06.106Z  

```py
# Solution as follows

random =  ['beetroot', 'horlicks', 'pineapple', 'peanuts', 'beetroot', 'horlicks', 'peanuts', 'apple']

item = input()
random.remove(item)
print(random)
```

---

[View on CodeChef](https://www.codechef.com/problems/PYTHCL102C)