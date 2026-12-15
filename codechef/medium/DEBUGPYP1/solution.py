# your code goes here
a, b = map(int, input().split())
if a + b + (a * b) == 111: # use * for multiplication
    print("YES")   # indentation was incorrect previously
else:
    print("NO")
