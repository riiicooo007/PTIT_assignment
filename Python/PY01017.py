from itertools import groupby

t=int(input())
for _ in range(t):
    s = ""
    for c, g in groupby(input()):
        s += str(len(list(g))) + c
    print(s)
