# LCPPCL115B - Rating 650

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Printing numbers 10 - 0

Listen

Let us change the problem a bit.

### Task

Write a program to print numbers from $10$ to $0$ on separate lines:

- Think of where the loop should start from, declare a `variable` ***`a`** * and initialise it to that value.
- Use the `while` syntax to create a `loop`,
- Think of what condition would stop the loop when the iterator reaches its end.
- Think of how to adjust the value of the iterator within each iteration. Would it be incremented or decremented?
### Expected Output:
```
10
9
8
7
6
5
4
3
2
1
0

```

## Solution

**Language:** Python  
**Runtime:** 0.01 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T15:59:53.572Z  

```py
a = 10

while a >=0:
    print(a)
    a = a - 1
```

---

[View on CodeChef](https://www.codechef.com/problems/LCPPCL115B)