# DEBUGPYL7 - Rating 450

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Logical Error or Wrong Answer (WA)

Listen

A logical error is an error in a program that occurs when the code compiles and runs without producing any error messages, but it does not produce the expected or desired output.

Instead, it performs a different computation or provides incorrect results due to a flaw in the algorithm or logic of the program.

Logical errors are the hardest to find in a program. One needs to have enough debugging practice to figure out logical errors.

They can be categorized into different types:

- Incorrect Conditions
- Incorrect Index
- Incorrect variable usage

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T09:36:05.580Z  

```cpp
# add if statement for b = 0 and else for b != 0

a, b = map(int, input().split())
if b==0:
  print("infinity")
else:
  print(a // b)

```

---

[View on CodeChef](https://www.codechef.com/problems/DEBUGPYL7)