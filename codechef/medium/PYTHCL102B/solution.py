# Solution as follows

colors = ['red', 'green', 'blue']
color1, color2 = input().split()

colors.insert(0, color1)
colors.insert(2, color2)

print(colors)