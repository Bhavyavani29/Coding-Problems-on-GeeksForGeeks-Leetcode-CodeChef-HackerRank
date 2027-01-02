# LCPPCL115C - Rating 650

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Odd numbers

Listen

### Task

Write a program to print odd numbers between $10$ to $20$ on separate lines:

- Think of where the loop should start from, declare a `variable` ***`a`** * and initialise it to that value.
- Use the `while` syntax to create a `loop`,
- Think of what condition would stop the loop when the iterator reaches its end.
- Think of how to adjust the value of the iterator within each iteration. Would it be incremented or decremented? By what value should it be incremented or decremented?
#### Expected output:
```
11
13
15
17
19

```

## Solution

**Language:** Python  
**Runtime:** 0.01 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T16:00:12.375Z  

```py
a = 11

while a<20:
    print(a)
    a = a + 2
```

---

[View on CodeChef](https://www.codechef.com/problems/LCPPCL115C)