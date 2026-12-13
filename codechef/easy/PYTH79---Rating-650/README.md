# PYTH79 - Rating 650

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Multiple Choice Question

What will be the output of this code?

```
a = 0
b = -10

if a >= b:
   print("a is greater or equal to b.")
if (a == 0) or (b == 0):
   print("At least one is 0.")
if (a == 0) and (b == 0):
   print("Both are 0.")
print("Program ends")

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T15:58:30.122Z  

```cpp
# The following helps accept multiple user input
z, x, c = map(int, input().split())

# solution as follows

if c > x or c > z:
    print("PASS")
else:
    print("FAIL")
```

---

[View on CodeChef](https://www.codechef.com/problems/PYTH79)